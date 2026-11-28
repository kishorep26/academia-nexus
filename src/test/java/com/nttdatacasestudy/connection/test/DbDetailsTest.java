package com.nttdatacasestudy.connection.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.nttdatacasestudy.connection.DbDetails;
import org.junit.jupiter.api.Test;

class DbDetailsTest {

  @Test
  void convertsMysqlUrlToJdbc() {
    assertEquals(
        "jdbc:mysql://gateway.example.com:4000/test?sslMode=REQUIRED&connectionTimeZone=UTC",
        DbDetails.toJdbcUrl("mysql://user.root:s3cr@t@gateway.example.com:4000/test"));
  }

  @Test
  void keepsJdbcUrlUnchanged() {
    String url = "jdbc:mysql://localhost:3306/institute";
    assertEquals(url, DbDetails.toJdbcUrl(url));
  }

  @Test
  void returnsNullWhenUnset() {
    assertNull(DbDetails.toJdbcUrl(null));
    assertNull(DbDetails.toJdbcUrl(""));
  }

  @Test
  void redactsPassword() {
    assertEquals("mysql://user:****@host:3306/db", DbDetails.redact("mysql://user:pw@host:3306/db"));
  }
}
