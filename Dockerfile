# Build stage: Maven Wrapper (pinned in .mvn/wrapper) on JDK 25
FROM eclipse-temurin:25-jdk AS build
# The wrapper pins the SHA-256 of the .zip distribution; without unzip it would fetch the .tar.gz and fail that check.
RUN apt-get update \
    && apt-get install -y --no-install-recommends unzip \
    && rm -rf /var/lib/apt/lists/*
WORKDIR /app
COPY .mvn .mvn
# database.sql is read by a unit test that checks the seed data; it is not part of the final image.
COPY mvnw pom.xml database.sql ./
COPY src ./src
# Unit tests run here; DB integration tests are skipped because DB_URL is not set at build time.
RUN ./mvnw -B package

# Run stage: Tomcat 11 (Jakarta Servlet 6.1 / JSP 4.0) on a Java 25 JRE
FROM tomcat:11.0-jre25-temurin

RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/TrainingInstitute.war /usr/local/tomcat/webapps/ROOT.war

# Disable Tomcat shutdown port (fixes "Invalid shutdown command" errors on Render)
RUN sed -i 's/port="8005"/port="-1"/' /usr/local/tomcat/conf/server.xml

# DB_URL, DB_USER and DB_PASS are read from the container environment at runtime.
EXPOSE 8080
CMD ["catalina.sh", "run"]
