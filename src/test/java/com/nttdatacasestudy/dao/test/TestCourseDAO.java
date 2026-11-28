package com.nttdatacasestudy.dao.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nttdatacasestudy.dao.CourseDAO;
import com.nttdatacasestudy.daoimpl.CourseDAOImpl;
import com.nttdatacasestudy.dto.Course;
import com.nttdatacasestudy.exceptions.DAOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

/**
 * This class contains the course dao testing details.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 1.2
 */

@EnabledIfEnvironmentVariable(named = "DB_URL", matches = ".+", disabledReason = "integration test: needs a MySQL database (DB_URL, DB_USER, DB_PASS)")
public class TestCourseDAO {

  CourseDAO coursedao = new CourseDAOImpl();

  @Test
    void testAddNewCode_Pass() throws DAOException {

    Course course = new Course();

    // unique id so the test can be re-run against the same database
    course.setCourseID(1000 + (int) (System.currentTimeMillis() % 1_000_000));
    course.setCourseName("Electronics");
    course.setInstituteID(2);

    assertTrue(coursedao.addNewCourse(course));

  }

}
