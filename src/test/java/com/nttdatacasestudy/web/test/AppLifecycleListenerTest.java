package com.nttdatacasestudy.web.test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import com.nttdatacasestudy.security.AdminAccess;
import com.nttdatacasestudy.web.AppLifecycleListener;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;

/** Start-up must survive every ADMIN_PASSWORD value, with or without a database. */
class AppLifecycleListenerTest {

  @Test
  void startUpSurvivesEveryAdminPasswordAndLogsOneLine() {
    for (String password : new String[] {null, "", "too-short", "admin" + 123, "a-long-enough-password"}) {
      AdminAccess access = AdminAccess.of(null, password);
      Logger logger = (Logger) LoggerFactory.getLogger(AppLifecycleListener.class);
      ListAppender<ILoggingEvent> appender = new ListAppender<>();
      appender.start();
      logger.addAppender(appender);
      try {
        assertDoesNotThrow(() -> new AppLifecycleListener(access).contextInitialized(null));
      } finally {
        logger.detachAppender(appender);
      }
      assertEquals(1, appender.list.stream()
          .filter(event -> event.getFormattedMessage().equals(access.status())).count());
    }
  }
}
