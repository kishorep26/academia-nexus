package com.nttdatacasestudy.web;

import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;
import com.nttdatacasestudy.connection.DbConnection;
import com.nttdatacasestudy.security.CredentialStore;
import com.nttdatacasestudy.security.CredentialStore.Account;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Collections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Upgrades stored passwords when the web application starts, and releases JDBC
 * resources when it stops, so Tomcat does not report leaked drivers or threads on
 * redeploy or shutdown.
 */
@WebListener
public class AppLifecycleListener implements ServletContextListener {

  private static final Logger LOGGER = LoggerFactory.getLogger(AppLifecycleListener.class);

  /**
   * Hashes any password still stored in plaintext. Safe to run on every start: rows that
   * already hold a hash are left alone. A failure is logged and does not stop the app.
   */
  @Override
  public void contextInitialized(ServletContextEvent event) {
    if (System.getenv("DB_URL") == null) {
      LOGGER.info("DB_URL is not set; skipping the password migration");
      return;
    }
    try (Connection con = DbConnection.getDatabaseConnection()) {
      int hashed = CredentialStore.migrate(con);
      LOGGER.info("Password migration complete ({} plaintext password(s) hashed)", hashed);

      // The admin password comes from the environment, so the public seed value never stays live.
      String adminPassword = System.getenv("ADMIN_PASSWORD");
      String adminId = System.getenv().getOrDefault("ADMIN_ID", "admin");
      if (adminPassword != null && adminPassword.length() >= 12
          && CredentialStore.ensurePassword(con, Account.ADMIN, adminId, adminPassword)) {
        LOGGER.info("Admin password set from ADMIN_PASSWORD");
      }
    } catch (SQLException | IllegalStateException ex) {
      LOGGER.error("Password migration failed: {}", ex.getMessage());
    }
  }

  @Override
  public void contextDestroyed(ServletContextEvent event) {
    DbConnection.shutdown();
    AbandonedConnectionCleanupThread.checkedShutdown();

    ClassLoader webappLoader = Thread.currentThread().getContextClassLoader();
    for (Driver driver : Collections.list(DriverManager.getDrivers())) {
      if (driver.getClass().getClassLoader() == webappLoader) {
        try {
          DriverManager.deregisterDriver(driver);
          LOGGER.info("Deregistered JDBC driver {}", driver.getClass().getName());
        } catch (SQLException ex) {
          LOGGER.warn("Could not deregister JDBC driver {}: {}", driver.getClass().getName(), ex.getMessage());
        }
      }
    }
  }
}
