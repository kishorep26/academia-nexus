package com.nttdatacasestudy.dao.test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import com.nttdatacasestudy.dao.AdminDAO;
import com.nttdatacasestudy.daoimpl.AdminDAOImpl;
import com.nttdatacasestudy.dto.Admin;
import com.nttdatacasestudy.exceptions.DAOException;



/**
 * This class contains the admin dao testing details.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 1.2
 */

@EnabledIfEnvironmentVariable(named = "DB_URL", matches = ".+", disabledReason = "integration test: needs a MySQL database (DB_URL, DB_USER, DB_PASS)")
public class TestAdminDAO {


  @Test
  void testValidateAdminLogin_Positive() throws DAOException {
    AdminDAO admindao = new AdminDAOImpl();
    Admin admin = new Admin();
    admin.setAdminID("admin");
    admin.setAdminPassword("admin123");

    assertTrue(admindao.validateAdminForLogin(admin));
  }

  @Test
  void testValidateAdminLogin_Negative() throws DAOException {
    AdminDAO admindao = new AdminDAOImpl();
    Admin admin = new Admin();
    admin.setAdminID("admin");
    admin.setAdminPassword("admin1234");

    assertFalse(admindao.validateAdminForLogin(admin));
  }

}
