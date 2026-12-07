package com.nttdatacasestudy.security.test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nttdatacasestudy.security.PasswordHasher;
import org.junit.jupiter.api.Test;

class PasswordHasherTest {

  @Test
  void hashVerifiesOnlyTheRightPassword() {
    String stored = PasswordHasher.hash("s3cret pass");
    assertTrue(PasswordHasher.isHash(stored));
    assertTrue(PasswordHasher.verify("s3cret pass", stored));
    assertFalse(PasswordHasher.verify("s3cret pas", stored));
    assertFalse(PasswordHasher.needsRehash(stored));
  }

  @Test
  void sameSecretGetsDifferentSalts() {
    assertNotEquals(PasswordHasher.hash("same"), PasswordHasher.hash("same"));
  }

  @Test
  void legacyPlaintextStillVerifiesAndNeedsRehash() {
    assertTrue(PasswordHasher.verify("admin123", "admin123"));
    assertFalse(PasswordHasher.verify("admin12", "admin123"));
    assertTrue(PasswordHasher.needsRehash("admin123"));
  }

  @Test
  void weakerOrMalformedHashesAreHandled() {
    assertTrue(PasswordHasher.needsRehash("pbkdf2-sha256$1000$AAAA$AAAA"));
    assertFalse(PasswordHasher.verify("x", "pbkdf2-sha256$oops$AAAA$AAAA"));
    assertFalse(PasswordHasher.verify("x", "pbkdf2-sha256$1000$AAAA"));
    assertFalse(PasswordHasher.verify(null, "x"));
    assertFalse(PasswordHasher.verify("x", null));
  }
}
