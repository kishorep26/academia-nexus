package com.nttdatacasestudy.connection.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nttdatacasestudy.connection.DbConnection;
import java.sql.Connection;
import java.sql.SQLException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

/**
 * Connection pool integration test.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 2.0
 */
@EnabledIfEnvironmentVariable(named = "DB_URL", matches = ".+", disabledReason = "integration test: needs a MySQL database (DB_URL, DB_USER, DB_PASS)")
class ConnectionTest {

  @Test
  void pooledConnectionIsValid() throws SQLException {
    try (Connection con = DbConnection.getDatabaseConnection()) {
      assertTrue(con.isValid(2));
    }
  }
}
