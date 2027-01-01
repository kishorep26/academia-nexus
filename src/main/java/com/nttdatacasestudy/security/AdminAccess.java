package com.nttdatacasestudy.security;

/**
 * Decides whether admin sign-in is on, and checks admin sign-ins.
 *
 * <p>The admin password comes only from the {@code ADMIN_PASSWORD} environment variable. The
 * {@code admin} table is never consulted, so a password left there by an old seed cannot sign in.
 * Every password this public repository ever contained for the admin is shorter than
 * {@link #MIN_PASSWORD_LENGTH}, so the length rule also refuses those as the variable's value.
 */
public final class AdminAccess {

  public static final int MIN_PASSWORD_LENGTH = 12;

  /** Shown on the sign-in page while admin sign-in is off. */
  public static final String OFF_MESSAGE =
      "Admin sign-in is switched off until the site owner sets a password";

  private static final String DEFAULT_ADMIN_ID = "admin";

  private final String adminId;
  /** Hash of the configured password, or null when admin sign-in is off. */
  private final String passwordHash;
  private final String status;

  private AdminAccess(String adminId, String passwordHash, String status) {
    this.adminId = adminId;
    this.passwordHash = passwordHash;
    this.status = status;
  }

  /** The access rules for this process, read from the environment once. */
  public static AdminAccess current() {
    return Holder.CURRENT;
  }

  /**
   * Builds the access rules from the values of {@code ADMIN_ID} and {@code ADMIN_PASSWORD}; either
   * may be null. Never throws: an unusable password switches admin sign-in off.
   */
  public static AdminAccess of(String adminId, String password) {
    String id = adminId == null || adminId.isBlank() ? DEFAULT_ADMIN_ID : adminId;
    if (password == null || password.isBlank()) {
      return new AdminAccess(id, null, "Admin sign-in is OFF: ADMIN_PASSWORD is not set");
    }
    // Surrounding spaces do not count, so a short password cannot be padded past the rule.
    if (password.strip().length() < MIN_PASSWORD_LENGTH) {
      return new AdminAccess(id, null,
          "Admin sign-in is OFF: ADMIN_PASSWORD is shorter than " + MIN_PASSWORD_LENGTH + " characters");
    }
    return new AdminAccess(id, PasswordHasher.hash(password),
        "Admin sign-in is on, with the password from ADMIN_PASSWORD");
  }

  public boolean isEnabled() {
    return passwordHash != null;
  }

  /** One line for the start-up log. Never contains the password. */
  public String status() {
    return status;
  }

  /** Checks an admin sign-in. Always false while admin sign-in is off. */
  public boolean verify(String id, String password) {
    if (!isEnabled() || id == null || password == null) {
      return false;
    }
    // Check the password even for a wrong id, so response time does not reveal the right one.
    boolean passwordMatches = PasswordHasher.verify(password, passwordHash);
    return passwordMatches && adminId.equals(id);
  }

  private static final class Holder {
    private static final AdminAccess CURRENT =
        AdminAccess.of(System.getenv("ADMIN_ID"), System.getenv("ADMIN_PASSWORD"));
  }
}
