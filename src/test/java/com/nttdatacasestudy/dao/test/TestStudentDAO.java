package com.nttdatacasestudy.dao.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nttdatacasestudy.dao.StudentDAO;
import com.nttdatacasestudy.daoimpl.StudentDAOImpl;
import com.nttdatacasestudy.dto.Student;
import com.nttdatacasestudy.exceptions.DAOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

/**
 * This class contains the student dao testing details.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 1.2
 */

@EnabledIfEnvironmentVariable(named = "DB_URL", matches = ".+", disabledReason = "integration test: needs a MySQL database (DB_URL, DB_USER, DB_PASS)")
public class TestStudentDAO {

  StudentDAO studentdao = new StudentDAOImpl();

  @Test
    void testAddNewStudent_Pass() throws DAOException {

    Student student = new Student();

    // unique id (max 20 chars) so the test can be re-run against the same database
    student.setUserID("it" + System.currentTimeMillis());
    student.setEmailID("kish@gmail.com");
    student.setAddress("TR Nagar");
    student.setNumber("+919845611328");
    student.setQualification("B.E. Graduate");
    student.setStudentName("Kishore");
    student.setStudentPassword("kish");

    assertTrue(studentdao.addNewStudent(student));

  }

  @Test
    void testValidateStudentLogin() throws DAOException {
    Student student = new Student();
    student.setUserID("pras123");
    student.setStudentPassword("pras123");

    assertTrue(studentdao.validateStudentForLogin(student));
  }

  @Test
    void testUpdateStudent() throws DAOException {
    Student student = new Student();
    student.setUserID("stu1");
    student.setStudentPassword("prash123");

    if (studentdao.validateStudentForLogin(student)) {
      student.setEmailID("pras@gmail.com");
      student.setStudentName("prashwitha");
      student.setQualification("BE");
      student.setStudentPassword("123prash");
      student.setNumber("8989895555");
      student.setAddress("Jayanagar");

      assertTrue(studentdao.updateStudentRecord(student));
    }

  }
}
