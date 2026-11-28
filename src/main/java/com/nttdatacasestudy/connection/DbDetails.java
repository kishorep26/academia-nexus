package com.nttdatacasestudy.connection;

/**
 * Database connection details, read from environment variables at runtime.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 2.0
 */
public final class DbDetails {
  public static final String DRIVER_NAME = "com.mysql.cj.jdbc.Driver";

  private DbDetails() {
  }

  public static String getUserName() {
    return System.getenv("DB_USER");
  }

  public static String getPassword() {
    return System.getenv("DB_PASS");
  }

  /** Returns DB_URL converted to a JDBC URL, or null if it is not set. */
  public static String getJdbcUrl() {
    return toJdbcUrl(System.getenv("DB_URL"));
  }

  /**
   * Converts a TiDB/MySQL style URL ({@code mysql://user:pass@host:port/db}) to
   * a JDBC URL. Values already starting with {@code jdbc:mysql://} are returned
   * unchanged.
   */
  public static String toJdbcUrl(String rawUrl) {
    if (rawUrl == null || rawUrl.isEmpty()) {
      return null;
    }
    if (rawUrl.startsWith("mysql://")) {
      String withoutPrefix = rawUrl.substring("mysql://".length());
      int atIndex = withoutPrefix.lastIndexOf('@');
      String hostAndDb = atIndex >= 0 ? withoutPrefix.substring(atIndex + 1) : withoutPrefix;
      return "jdbc:mysql://" + hostAndDb + "?sslMode=REQUIRED&connectionTimeZone=UTC";
    }
    return rawUrl;
  }

  /** Masks any inline password in a URL for logging. */
  public static String redact(String url) {
    return url == null ? null : url.replaceAll(":[^:@/]+@", ":****@");
  }
}
