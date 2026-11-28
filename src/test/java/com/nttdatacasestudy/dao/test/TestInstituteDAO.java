package com.nttdatacasestudy.dao.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nttdatacasestudy.dao.InstituteDAO;
import com.nttdatacasestudy.daoimpl.InstituteDAOImpl;
import com.nttdatacasestudy.dto.Institute;
import com.nttdatacasestudy.exceptions.DAOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

/**
 * This class contains the institute dao testing details.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 1.2
 */

@EnabledIfEnvironmentVariable(named = "DB_URL", matches = ".+", disabledReason = "integration test: needs a MySQL database (DB_URL, DB_USER, DB_PASS)")
public class TestInstituteDAO {

  InstituteDAO institutedao = new InstituteDAOImpl();

  @Test
    void testAddNewInstitute_Pass() throws DAOException {
    Institute institute = new Institute();

    institute.setInstituteID(40);
    institute.setInstituteName("AIT");
    institute.setInstitutePassword("AIT123");
    institute.setAffiliationDate("1990-10-20");
    institute.setAddress("ait,bangalore");
    institute.setSeats(510);

    assertTrue(institutedao.addNewInstitution(institute));
    assertTrue(institutedao.deleteInstitute(40)); // clean up so the test is repeatable

  }

  @Test
    void testValidateInstituteLogin() throws DAOException {
    Institute institute = new Institute();
    institute.setInstituteID(2);
    institute.setInstitutePassword("NHCE123");

    assertTrue(institutedao.validateInstituteForLogin(institute));
  }
    
  @Test
    void testDeleteInstitute() throws DAOException {
    Institute institute = new Institute();
    institute.setInstituteID(41);
    institute.setInstituteName("Temp");
    institute.setInstitutePassword("temp123");
    institute.setAffiliationDate("2000-01-01");
    institute.setAddress("temp");
    institute.setSeats(1);
    assertTrue(institutedao.addNewInstitution(institute));

    assertTrue(institutedao.deleteInstitute(41));
  }
    
  @Test
    void testUpdateInstitute() throws DAOException {
    Institute institute = new Institute();
    institute.setInstituteID(20);
    institute.setInstitutePassword("KSIT123");
    if (institutedao.validateInstituteForLogin(institute)) {
      institute.setInstituteName("KSIT");
      institute.setInstitutePassword("ksit123");
      institute.setAddress("Vajrahalli");
      institute.setSeats(230);
      assertTrue(institutedao.updateInstituteRecord(institute));
    }
  }

}
