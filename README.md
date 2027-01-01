# Academia Nexus: Training Institute Management System

A Java web application for training institutes. Admins, institutes and students each sign in to their own area to manage courses and faculty, send and decide admission requests, and leave feedback. It is a Jakarta Servlet and JSP application on Tomcat that talks to a MySQL-compatible database over JDBC.

**Live demo:** https://academia-nexus-8u6b.onrender.com

## Technology Stack

- **Backend:** Java 25 (LTS), Jakarta Servlet 6.1 / Jakarta Pages (JSP) 4.0, JDBC
- **Database:** TiDB Cloud (MySQL compatible), MySQL Connector/J 26.10, Apache Commons DBCP2 connection pool
- **Build Tool:** Maven 3.10 via the Maven Wrapper (`./mvnw`)
- **Server:** Apache Tomcat 11.0
- **Deployment:** Render (Docker: `eclipse-temurin:25-jdk` build, `tomcat:11.0-jre25-temurin` runtime)
- **Logging:** SLF4J 2 with Logback 1.6
- **Testing:** JUnit 6 (Jupiter); CI on GitHub Actions with a MySQL service

## 📁 Project Structure

```
TrainingInstitute/
├── src/
│   ├── main/
│   │   ├── java/com/nttdatacasestudy/
│   │   │   ├── connection/      # Database connection
│   │   │   ├── dao/             # Data Access Object interfaces
│   │   │   ├── daoimpl/         # DAO implementations
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── exceptions/      # Custom exceptions
│   │   │   └── mapper/          # ResultSet mappers
│   │   ├── resources/           # Configuration files
│   │   └── webapp/              # JSP pages, CSS, JS
│   └── test/                    # Test files
├── .mvn/wrapper/                # Maven Wrapper configuration
├── mvnw, mvnw.cmd               # Maven Wrapper scripts
├── Dockerfile                   # Docker configuration
├── pom.xml                      # Maven dependencies
└── database.sql                 # Complete database schema & data
```

## ✨ Features

### Admin Module
- ✅ Login/Logout
- ✅ View all institutes
- ✅ View all students
- ✅ Manage courses
- ✅ Manage faculty
- ✅ View admission requests
- ✅ View feedback

### Student Module
- ✅ Registration
- ✅ Login/Logout
- ✅ View profile
- ✅ Browse courses
- ✅ Submit admission requests
- ✅ Submit feedback
- ✅ View admission status

### Institute Module
- ✅ Login/Logout
- ✅ View profile
- ✅ Manage courses
- ✅ Manage faculty
- ✅ View admission requests
- ✅ Approve/Reject admissions
- ✅ View feedback

## 📊 Database Schema

The application uses 7 tables:
- `admin` - Admin account (its password is not used; see `ADMIN_PASSWORD`)
- `institute` - Training institutes
- `student` - Student information
- `course` - Courses offered
- `faculty` - Faculty members
- `admissionrequest` - Student admission requests
- `feedback` - Student feedback

See `database.sql` for complete schema.

## 🔧 Configuration

### Environment Variables

| Variable | Description | Example |
|----------|-------------|---------|
| `DB_URL` | Database connection URL | `mysql://user:pass@host:port/db` |
| `DB_USER` | Database username | `root` |
| `DB_PASS` | Database password | `password123` |
| `ADMIN_PASSWORD` | The admin password, at least 12 characters. Without it admin sign-in is switched off; the rest of the site works | (secret) |
| `ADMIN_ID` | Optional. The ID the admin signs in with | `admin` |

Institute and student passwords are stored as salted PBKDF2-HMAC-SHA256 hashes. On startup the app widens the password columns if needed and hashes any password still stored in plaintext (for example the seed rows in `database.sql`), so the seed file can stay readable.

### Logging

`src/main/resources/logback.xml` logs to the console (Tomcat's `catalina.out` / container logs).

## 🧪 Build and Run Locally

Requires JDK 25; Maven is downloaded by the wrapper.

```bash
./mvnw verify                 # compile (javac -Xlint:all -Werror) and run unit tests
```

Database integration tests run when `DB_URL`, `DB_USER` and `DB_PASS` point at a MySQL database loaded from `database.sql`:

```bash
mysql -u root institute < database.sql
DB_URL=jdbc:mysql://localhost:3306/institute DB_USER=root DB_PASS=secret ./mvnw verify
```

Deploy `target/TrainingInstitute.war` to Tomcat 11, or build the Docker image:

```bash
docker build -t academia-nexus .
docker run -p 8080:8080 -e DB_URL=... -e DB_USER=... -e DB_PASS=... -e ADMIN_PASSWORD=... academia-nexus
```

Built as part of NTT Data case study project.

## License

MIT. See [LICENSE](LICENSE).
