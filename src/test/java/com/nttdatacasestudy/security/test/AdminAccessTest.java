package com.nttdatacasestudy.security.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nttdatacasestudy.security.AdminAccess;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class AdminAccessTest {

  /** The starting password older versions of this repository published. */
  private static final String PUBLISHED = "admin" + 123;
  private static final String STRONG = "twelve-chars";

  @Test
  void passwordOfTwelveCharactersFromTheEnvironmentSignsIn() {
    AdminAccess access = AdminAccess.of(null, STRONG);
    assertEquals(12, STRONG.length());
    assertTrue(access.isEnabled());
    assertTrue(access.verify("admin", STRONG));
    assertFalse(access.verify("admin", STRONG + "x"));
    assertFalse(access.verify("other", STRONG));
    assertFalse(access.verify(null, STRONG));
    assertFalse(access.verify("admin", null));
    assertFalse(access.status().contains(STRONG));
  }

  @Test
  void adminIdFromTheEnvironmentReplacesTheDefault() {
    AdminAccess access = AdminAccess.of("owner", STRONG);
    assertTrue(access.verify("owner", STRONG));
    assertFalse(access.verify("admin", STRONG));
    assertTrue(AdminAccess.of(" ", STRONG).verify("admin", STRONG));
  }

  @Test
  void publishedPasswordIsRefusedWhenThePasswordIsSet() {
    assertFalse(AdminAccess.of(null, STRONG).verify("admin", PUBLISHED));
  }

  @Test
  void publishedPasswordIsRefusedWhenTheEnvironmentHoldsIt() {
    AdminAccess access = AdminAccess.of(null, PUBLISHED);
    assertFalse(access.isEnabled());
    assertFalse(access.verify("admin", PUBLISHED));

    String padded = "  " + PUBLISHED + "    ";
    assertFalse(AdminAccess.of(null, padded).verify("admin", padded));
  }

  @Test
  void missingOrShortPasswordSwitchesAdminSignInOff() {
    for (String password : new String[] {null, "", " ".repeat(20), "eleven-char"}) {
      AdminAccess access = AdminAccess.of(null, password);
      assertFalse(access.isEnabled());
      assertFalse(access.verify("admin", password));
      assertFalse(access.verify("admin", PUBLISHED));
      assertTrue(access.status().startsWith("Admin sign-in is OFF: ADMIN_PASSWORD is "));
    }
  }

  @Test
  void signInPageShowsTheMessage() throws IOException {
    assertEquals("Admin sign-in is switched off until the site owner sets a password",
        AdminAccess.OFF_MESSAGE);
    String page = Files.readString(Path.of("src/main/webapp/AdminLogin.jsp"));
    assertTrue(page.contains("AdminAccess.current().isEnabled()"));
    assertTrue(page.contains("AdminAccess.OFF_MESSAGE"));
  }

  @Test
  void seedFileDoesNotHoldThePublishedPassword() throws IOException {
    assertFalse(Files.readString(Path.of("database.sql")).contains(PUBLISHED));
  }
}
