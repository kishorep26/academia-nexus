package com.nttdatacasestudy.dao.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nttdatacasestudy.dao.FacultyDAO;
import com.nttdatacasestudy.daoimpl.FacultyDAOImpl;
import com.nttdatacasestudy.dto.Faculty;
import com.nttdatacasestudy.exceptions.DAOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

/**
 * This class contains the faculty dao testing details.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 1.2
 */

@EnabledIfEnvironmentVariable(named = "DB_URL", matches = ".+", disabledReason = "integration test: needs a MySQL database (DB_URL, DB_USER, DB_PASS)")
public class TestFacultyDAO {

  FacultyDAO facultydao = new FacultyDAOImpl();

  @Test
    void testAddNewFaculty_Pass() throws DAOException {

    Faculty faculty = new Faculty();

    faculty.setFacultyName("Shubha Y");
    faculty.setInstituteID(11);

    assertTrue(facultydao.addNewFaculty(faculty));
  }
}
