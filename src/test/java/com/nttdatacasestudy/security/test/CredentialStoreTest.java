package com.nttdatacasestudy.security.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nttdatacasestudy.security.CredentialStore;
import com.nttdatacasestudy.security.CredentialStore.Account;
import com.nttdatacasestudy.security.PasswordHasher;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Runs the password migration against an in-memory database shaped like database.sql. */
class CredentialStoreTest {

  private static final AtomicInteger DB_COUNTER = new AtomicInteger();
  private Connection con;

  @BeforeEach
  void seed() throws SQLException {
    con = DriverManager.getConnection("jdbc:h2:mem:cs" + DB_COUNTER.incrementAndGet()
        + ";MODE=MySQL;DATABASE_TO_LOWER=TRUE");
    try (Statement st = con.createStatement()) {
      st.execute("create table admin (adminID varchar(15) primary key, adminPassword varchar(15) not null)");
      st.execute("create table institute (instituteID int primary key, instituteName varchar(30),"
          + " institutePassword varchar(15) not null)");
      st.execute("create table student (userID varchar(15) primary key, studentPassword varchar(15) not null)");
      st.execute("insert into admin values ('admin', 'admin123')");
      st.execute("insert into institute values (101, 'Alpha', 'alpha@101')");
      st.execute("insert into student values ('stu1', 'pass1')");
    }
  }

  @AfterEach
  void close() throws SQLException {
    con.close();
  }

  @Test
  void migrationWidensColumnsAndHashesEveryPlaintextPassword() throws SQLException {
    assertEquals(3, CredentialStore.migrate(con));

    assertEquals(255, columnSize("admin", "adminpassword"));
    assertEquals(255, columnSize("student", "studentpassword"));
    assertTrue(PasswordHasher.isHash(stored("select adminPassword from admin")));
    assertTrue(PasswordHasher.isHash(stored("select institutePassword from institute")));

    assertTrue(CredentialStore.verify(con, Account.ADMIN, "admin", "admin123"));
    assertTrue(CredentialStore.verify(con, Account.INSTITUTE, 101, "alpha@101"));
    assertTrue(CredentialStore.verify(con, Account.STUDENT, "stu1", "pass1"));
    assertFalse(CredentialStore.verify(con, Account.STUDENT, "stu1", "wrong"));
    assertFalse(CredentialStore.verify(con, Account.STUDENT, "nobody", "pass1"));

    assertEquals(0, CredentialStore.migrate(con), "a second run changes nothing");
  }

  @Test
  void loginWorksBeforeTheMigrationAndUpgradesOnceColumnsAreWide() throws SQLException {
    // Column still varchar(15): the hash cannot be stored yet, but the login must not fail.
    assertTrue(CredentialStore.verify(con, Account.STUDENT, "stu1", "pass1"));
    assertEquals("pass1", stored("select studentPassword from student"));

    try (Statement st = con.createStatement()) {
      st.execute("alter table student modify studentPassword varchar(255) not null");
    }
    assertTrue(CredentialStore.verify(con, Account.STUDENT, "stu1", "pass1"));
    assertTrue(PasswordHasher.isHash(stored("select studentPassword from student")));
  }

  @Test
  void ensurePasswordReplacesTheSeedAdminPasswordOnce() throws SQLException {
    CredentialStore.migrate(con);
    String strong = "a-long-random-admin-password";

    assertTrue(CredentialStore.ensurePassword(con, Account.ADMIN, "admin", strong));
    assertFalse(CredentialStore.ensurePassword(con, Account.ADMIN, "admin", strong));
    assertFalse(CredentialStore.verify(con, Account.ADMIN, "admin", "admin123"));
    assertTrue(CredentialStore.verify(con, Account.ADMIN, "admin", strong));
    assertFalse(CredentialStore.ensurePassword(con, Account.ADMIN, "missing", strong));
  }

  private int columnSize(String table, String column) throws SQLException {
    try (ResultSet rs = con.getMetaData().getColumns(con.getCatalog(), null, table, column)) {
      assertTrue(rs.next(), table + "." + column);
      return rs.getInt("COLUMN_SIZE");
    }
  }

  private String stored(String sql) throws SQLException {
    try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
      assertTrue(rs.next());
      return rs.getString(1);
    }
  }
}
