package com.nttdatacasestudy.web;

import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;
import com.nttdatacasestudy.connection.DbConnection;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Collections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Releases JDBC resources when the web application stops, so Tomcat does not
 * report leaked drivers or threads on redeploy or shutdown.
 */
@WebListener
public class AppLifecycleListener implements ServletContextListener {

  private static final Logger LOGGER = LoggerFactory.getLogger(AppLifecycleListener.class);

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
