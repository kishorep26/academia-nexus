package com.nttdatacasestudy.connection;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.Duration;
import org.apache.commons.dbcp2.BasicDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Provides pooled JDBC connections (Apache Commons DBCP2) configured from the
 * DB_URL, DB_USER and DB_PASS environment variables.
 *
 * <p>Callers must close the returned connection (try-with-resources), which
 * returns it to the pool.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 2.0
 */
public final class DbConnection {

  private static final Logger LOGGER = LoggerFactory.getLogger(DbConnection.class);

  private static volatile BasicDataSource dataSource;

  private DbConnection() {
  }

  /**
   * Borrows a connection from the pool, creating the pool on first use.
   *
   * @return an open connection
   * @throws IllegalStateException if the environment is not configured or the
   *     database cannot be reached
   */
  public static Connection getDatabaseConnection() {
    try {
      return dataSource().getConnection();
    } catch (SQLException ex) {
      LOGGER.error("Database connection failed: {}", ex.getMessage());
      throw new IllegalStateException("Failed to connect to database: " + ex.getMessage(), ex);
    }
  }

  /** Closes the pool, if it was created. Called when the web application stops. */
  public static synchronized void shutdown() {
    BasicDataSource ds = dataSource;
    dataSource = null;
    if (ds != null) {
      try {
        ds.close();
        LOGGER.info("Database connection pool closed");
      } catch (SQLException ex) {
        LOGGER.warn("Error closing database connection pool: {}", ex.getMessage());
      }
    }
  }

  private static BasicDataSource dataSource() {
    BasicDataSource ds = dataSource;
    if (ds == null) {
      synchronized (DbConnection.class) {
        ds = dataSource;
        if (ds == null) {
          ds = createDataSource();
          dataSource = ds;
        }
      }
    }
    return ds;
  }

  private static BasicDataSource createDataSource() {
    String dbUrl = requireEnv(DbDetails.getJdbcUrl(), "DB_URL");
    String dbUser = requireEnv(DbDetails.getUserName(), "DB_USER");
    String dbPass = requireEnv(DbDetails.getPassword(), "DB_PASS");

    LOGGER.info("Creating database connection pool for {} as {}", DbDetails.redact(dbUrl), dbUser);

    BasicDataSource ds = new BasicDataSource();
    ds.setDriverClassName(DbDetails.DRIVER_NAME);
    ds.setUrl(dbUrl);
    ds.setUsername(dbUser);
    ds.setPassword(dbPass);
    ds.setMaxTotal(10);
    ds.setMaxIdle(5);
    ds.setMinIdle(0);
    ds.setMaxWait(Duration.ofSeconds(10));
    ds.setTestOnBorrow(true);
    ds.setDurationBetweenEvictionRuns(Duration.ofMinutes(1));
    ds.setMinEvictableIdle(Duration.ofMinutes(5));
    return ds;
  }

  private static String requireEnv(String value, String name) {
    if (value == null || value.isEmpty()) {
      throw new IllegalStateException(name + " environment variable is not set");
    }
    return value;
  }
}
