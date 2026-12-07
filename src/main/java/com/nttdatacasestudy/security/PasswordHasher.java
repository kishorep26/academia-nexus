package com.nttdatacasestudy.security;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Salted PBKDF2-HMAC-SHA256 password hashes, stored as
 * {@code pbkdf2-sha256$<iterations>$<salt>$<hash>} (salt and hash in unpadded Base64).
 *
 * <p>The iteration count is stored with each hash, so it can be raised later: {@link #needsRehash}
 * reports hashes made with fewer iterations (or legacy plaintext values) so callers can upgrade
 * them after a successful login.
 */
public final class PasswordHasher {

  /** OWASP Password Storage Cheat Sheet recommendation for PBKDF2-HMAC-SHA256. */
  public static final int ITERATIONS = 600_000;

  private static final String PREFIX = "pbkdf2-sha256";
  private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
  private static final int SALT_BYTES = 16;
  private static final int HASH_BITS = 256;
  private static final SecureRandom RANDOM = new SecureRandom();
  private static final Base64.Encoder ENCODER = Base64.getEncoder().withoutPadding();
  private static final Base64.Decoder DECODER = Base64.getDecoder();

  private PasswordHasher() {}

  /** Hashes a password with a fresh random salt. */
  public static String hash(String password) {
    byte[] salt = new byte[SALT_BYTES];
    RANDOM.nextBytes(salt);
    return format(ITERATIONS, salt, derive(password, salt, ITERATIONS));
  }

  /** Whether a stored value is a hash made by this class (as opposed to a legacy plaintext value). */
  public static boolean isHash(String stored) {
    return stored != null && stored.startsWith(PREFIX + "$");
  }

  /**
   * Checks a password against a stored value. A stored value that is not a hash is a legacy
   * plaintext password and is compared in constant time.
   */
  public static boolean verify(String password, String stored) {
    if (password == null || stored == null) {
      return false;
    }
    if (!isHash(stored)) {
      return MessageDigest.isEqual(
          password.getBytes(StandardCharsets.UTF_8), stored.getBytes(StandardCharsets.UTF_8));
    }
    String[] parts = stored.split("\\$");
    if (parts.length != 4) {
      return false;
    }
    try {
      int iterations = Integer.parseInt(parts[1]);
      byte[] salt = DECODER.decode(parts[2]);
      byte[] expected = DECODER.decode(parts[3]);
      return MessageDigest.isEqual(expected, derive(password, salt, iterations));
    } catch (IllegalArgumentException ex) {
      return false;
    }
  }

  /** Whether a stored value should be replaced by a fresh {@link #hash} after a successful login. */
  public static boolean needsRehash(String stored) {
    if (!isHash(stored)) {
      return true;
    }
    String[] parts = stored.split("\\$");
    try {
      return parts.length != 4 || Integer.parseInt(parts[1]) < ITERATIONS;
    } catch (NumberFormatException ex) {
      return true;
    }
  }

  private static String format(int iterations, byte[] salt, byte[] hash) {
    return PREFIX + "$" + iterations + "$" + ENCODER.encodeToString(salt) + "$" + ENCODER.encodeToString(hash);
  }

  private static byte[] derive(String password, byte[] salt, int iterations) {
    PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, HASH_BITS);
    try {
      return SecretKeyFactory.getInstance(ALGORITHM).generateSecret(spec).getEncoded();
    } catch (GeneralSecurityException ex) {
      throw new IllegalStateException(ALGORITHM + " is not available", ex);
    } finally {
      spec.clearPassword();
    }
  }
}
