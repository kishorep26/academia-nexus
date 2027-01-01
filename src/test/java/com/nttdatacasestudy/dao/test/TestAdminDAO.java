package com.nttdatacasestudy.dao.test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nttdatacasestudy.connection.DbConnection;
import com.nttdatacasestudy.dao.AdminDAO;
import com.nttdatacasestudy.daoimpl.AdminDAOImpl;
import com.nttdatacasestudy.dto.Admin;
import com.nttdatacasestudy.exceptions.DAOException;
import com.nttdatacasestudy.security.AdminAccess;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

/**
 * This class contains the admin dao testing details.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 1.3
 */
class TestAdminDAO {

  private static final String PUBLISHED = "admin" + 123;
  private static final String STRONG = "a-long-enough-password";

  @Test
  void testValidateAdminLogin_Positive() throws DAOException {
    AdminDAO dao = new AdminDAOImpl(AdminAccess.of(null, STRONG));
    assertTrue(dao.validateAdminForLogin(new Admin("admin", STRONG)));
  }

  @Test
  void testValidateAdminLogin_Negative() throws DAOException {
    for (String configured : new String[] {null, PUBLISHED, STRONG}) {
      AdminDAO dao = new AdminDAOImpl(AdminAccess.of(null, configured));
      assertFalse(dao.validateAdminForLogin(new Admin("admin", PUBLISHED)));
      assertFalse(dao.validateAdminForLogin(new Admin()));
    }
  }

  @Test
  @EnabledIfEnvironmentVariable(named = "DB_URL", matches = ".+", disabledReason = "integration test: needs a MySQL database (DB_URL, DB_USER, DB_PASS)")
  void publishedPasswordInAnOldDatabaseRowIsRefused() throws DAOException, SQLException {
    setStoredPassword(PUBLISHED);
    try {
      for (String configured : new String[] {null, STRONG}) {
        AdminDAO dao = new AdminDAOImpl(AdminAccess.of(null, configured));
        assertFalse(dao.validateAdminForLogin(new Admin("admin", PUBLISHED)));
      }
    } finally {
      setStoredPassword("pbkdf2-sha256$locked");
    }
  }

  private static void setStoredPassword(String value) throws SQLException {
    try (Connection con = DbConnection.getDatabaseConnection();
        PreparedStatement pst = con.prepareStatement("update admin set adminPassword = ? where adminID = 'admin'")) {
      pst.setString(1, value);
      assertTrue(pst.executeUpdate() == 1);
    }
  }
}
