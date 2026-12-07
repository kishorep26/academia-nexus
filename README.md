# Training Institute Management System

## Overview
A comprehensive Java-based web application for managing training institutes, students, courses, faculty, and admissions. This enterprise-grade system provides a complete solution for educational institutions to streamline operations, track student progress, manage course offerings, and handle administrative tasks efficiently.

## Key Features
- Student enrollment and profile management
- Course catalog and schedule administration
- Faculty assignment and resource allocation
- Admission process workflow and tracking
- Grade and performance management system
- Attendance tracking and reporting
- Administrative dashboard for institute operations
- Database-driven architecture with SQL persistence
- Docker containerization for easy deployment
- Responsive web interface for desktop and mobile

## Technology Stack
- Backend: Java, Spring Framework
- Frontend: JavaScript, HTML, CSS
- Build Tool: Maven (pom.xml)
- Database: SQL (database.sql schema)
- Containerization: Docker, Dockerfile
- Architecture: Model-View-Controller (MVC)

## Getting Started
1. Install Java JDK and Maven
2. Clone the repository and navigate to project directory
3. Set up database: Import database.sql schema
4. Configure database connection in application properties
5. Build the project: mvn clean install
6. Run the application: mvn spring-boot:run or java -jar target/education-institute.jar
7. Access the system at http://localhost:8080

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
- `admin` - Admin credentials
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
| `ADMIN_PASSWORD` | Optional. At startup the admin account's password is set to this (12+ characters), replacing the seed value | (secret) |
| `ADMIN_ID` | Optional. Admin account that `ADMIN_PASSWORD` applies to | `admin` |

Passwords are stored as salted PBKDF2-HMAC-SHA256 hashes. On startup the app widens the password columns if needed and hashes any password still stored in plaintext (for example the seed rows in `database.sql`), so the seed file can stay readable.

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
docker run -p 8080:8080 -e DB_URL=... -e DB_USER=... -e DB_PASS=... academia-nexus
```

Built as part of NTT Data case study project.
