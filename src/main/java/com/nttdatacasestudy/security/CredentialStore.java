package com.nttdatacasestudy.security;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Password checks and storage for the three account tables. Table and column names come only
 * from the {@link Account} constants, never from user input.
 */
public final class CredentialStore {

  private static final Logger LOGGER = LoggerFactory.getLogger(CredentialStore.class);

  /** Width the password columns need to hold a {@link PasswordHasher} hash. */
  static final int PASSWORD_COLUMN_WIDTH = 255;

  /** An account table and its id and password columns. */
  public enum Account {
    ADMIN("admin", "adminID", "adminPassword"),
    INSTITUTE("institute", "instituteID", "institutePassword"),
    STUDENT("student", "userID", "studentPassword");

    private final String table;
    private final String idColumn;
    private final String passwordColumn;

    Account(String table, String idColumn, String passwordColumn) {
      this.table = table;
      this.idColumn = idColumn;
      this.passwordColumn = passwordColumn;
    }
  }

  private CredentialStore() {}

  /**
   * Checks a login. On success, a legacy plaintext or outdated hash is replaced with a fresh hash.
   *
   * @param id the account id ({@code String} or {@code Integer}, matching the id column)
   */
  public static boolean verify(Connection con, Account account, Object id, String password)
      throws SQLException {
    if (id == null || password == null) {
      return false;
    }
    String stored;
    try (PreparedStatement pst = con.prepareStatement(
        "select " + account.passwordColumn + " from " + account.table + " where " + account.idColumn + " = ?")) {
      pst.setObject(1, id);
      try (ResultSet rs = pst.executeQuery()) {
        if (!rs.next()) {
          // Spend the same work as a real check so response time does not reveal unknown ids.
          PasswordHasher.verify(password, DUMMY_HASH);
          return false;
        }
        stored = rs.getString(1);
      }
    }
    if (!PasswordHasher.verify(password, stored)) {
      return false;
    }
    if (PasswordHasher.needsRehash(stored)) {
      try {
        updatePassword(con, account, id, password);
      } catch (SQLException ex) {
        // The login itself is valid; the upgrade is retried on the next login.
        LOGGER.warn("Could not upgrade the stored password for {}: {}", account.table, ex.getMessage());
      }
    }
    return true;
  }

  /** Stores a new password for an account, hashed. */
  public static void updatePassword(Connection con, Account account, Object id, String password)
      throws SQLException {
    try (PreparedStatement pst = con.prepareStatement(
        "update " + account.table + " set " + account.passwordColumn + " = ? where " + account.idColumn + " = ?")) {
      pst.setString(1, PasswordHasher.hash(password));
      pst.setObject(2, id);
      pst.executeUpdate();
    }
  }

  /**
   * Makes sure an account's password is the given one, without rewriting a matching hash.
   *
   * @return true if the stored password was changed
   */
  public static boolean ensurePassword(Connection con, Account account, Object id, String password)
      throws SQLException {
    String stored;
    try (PreparedStatement pst = con.prepareStatement(
        "select " + account.passwordColumn + " from " + account.table + " where " + account.idColumn + " = ?")) {
      pst.setObject(1, id);
      try (ResultSet rs = pst.executeQuery()) {
        if (!rs.next()) {
          return false;
        }
        stored = rs.getString(1);
      }
    }
    if (PasswordHasher.isHash(stored) && PasswordHasher.verify(password, stored)
        && !PasswordHasher.needsRehash(stored)) {
      return false;
    }
    updatePassword(con, account, id, password);
    return true;
  }

  /**
   * One-time, idempotent upgrade of existing data: widens each password column so it can hold a
   * hash, then hashes every password still stored in plaintext.
   *
   * @return how many plaintext passwords were hashed
   */
  public static int migrate(Connection con) throws SQLException {
    int hashed = 0;
    for (Account account : List.of(Account.values())) {
      widenPasswordColumn(con, account);
      Map<Object, String> plaintext = new LinkedHashMap<>();
      try (Statement st = con.createStatement();
          ResultSet rs = st.executeQuery(
              "select " + account.idColumn + ", " + account.passwordColumn + " from " + account.table)) {
        while (rs.next()) {
          String stored = rs.getString(2);
          if (stored != null && !PasswordHasher.isHash(stored)) {
            plaintext.put(rs.getObject(1), stored);
          }
        }
      }
      for (Map.Entry<Object, String> row : plaintext.entrySet()) {
        updatePassword(con, account, row.getKey(), row.getValue());
        hashed++;
      }
      if (!plaintext.isEmpty()) {
        LOGGER.info("Hashed {} plaintext password(s) in {}", plaintext.size(), account.table);
      }
    }
    return hashed;
  }

  private static void widenPasswordColumn(Connection con, Account account) throws SQLException {
    try (Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(
            "select " + account.passwordColumn + " from " + account.table + " where 1 = 0")) {
      if (rs.getMetaData().getPrecision(1) >= PASSWORD_COLUMN_WIDTH) {
        return;
      }
    }
    try (Statement st = con.createStatement()) {
      st.executeUpdate("alter table " + account.table + " modify " + account.passwordColumn
          + " varchar(" + PASSWORD_COLUMN_WIDTH + ") not null");
    }
    LOGGER.info("Widened {}.{} to varchar({})", account.table, account.passwordColumn, PASSWORD_COLUMN_WIDTH);
  }

  private static final String DUMMY_HASH = PasswordHasher.hash("timing-equalizer");
}
