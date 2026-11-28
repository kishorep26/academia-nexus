package com.nttdatacasestudy.dao.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nttdatacasestudy.dao.AdmissionRequestDAO;
import com.nttdatacasestudy.daoimpl.AdmissionRequestDAOImpl;
import com.nttdatacasestudy.dto.AdmissionRequest;
import com.nttdatacasestudy.exceptions.DAOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

/**
 * This class contains the admission request dao testing details.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 1.2
 */

@EnabledIfEnvironmentVariable(named = "DB_URL", matches = ".+", disabledReason = "integration test: needs a MySQL database (DB_URL, DB_USER, DB_PASS)")
public class TestAdmissionRequestDAO {

  AdmissionRequestDAO admissionrequestdao = new AdmissionRequestDAOImpl();

  @Test
  void testAddNewAdmissionRequest_Pass() throws DAOException {

    AdmissionRequest admissionrequest = new AdmissionRequest();
    java.util.Date date = new java.util.Date();
    java.sql.Date sqlDate = new java.sql.Date(date.getTime());

    admissionrequest.setUserID("kish123");
    admissionrequest.setCourseID(4);
    admissionrequest.setRequestDate(sqlDate);

    assertTrue(admissionrequestdao.addNewAdmissionRequest(admissionrequest));
  }
  
  @Test
    void testUpdateAdmissionRequestStatus() throws DAOException {
    assertTrue(admissionrequestdao.updateAdmissionRequestStatus("kish123", true));
  }
}

    