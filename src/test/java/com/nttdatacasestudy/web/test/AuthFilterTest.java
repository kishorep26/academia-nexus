package com.nttdatacasestudy.web.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import com.nttdatacasestudy.web.AuthFilter;
import com.nttdatacasestudy.web.AuthFilter.Public;
import com.nttdatacasestudy.web.AuthFilter.Restricted;
import com.nttdatacasestudy.web.AuthFilter.Role;
import com.nttdatacasestudy.web.AuthFilter.Unknown;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

class AuthFilterTest {

  @Test
  void loginAndRegistrationPagesArePublic() {
    for (String page : List.of("/index.jsp", "/AdminLogin.jsp", "/ValidateStudent.jsp", "/StudentRegistration.jsp")) {
      assertInstanceOf(Public.class, AuthFilter.accessFor(page), page);
    }
  }

  @Test
  void adminDataNeedsAdmin() {
    assertEquals(new Restricted(Role.ADMIN), AuthFilter.accessFor("/ViewAllStudent.jsp"));
    assertEquals(new Restricted(Role.ADMIN), AuthFilter.accessFor("/DeleteInstitute.jsp"));
  }

  @Test
  void institutePagesNeedInstitute() {
    assertEquals(new Restricted(Role.INSTITUTE), AuthFilter.accessFor("/ViewStudent.jsp"));
    assertEquals(new Restricted(Role.INSTITUTE), AuthFilter.accessFor("/AddNewCourse.jsp"));
  }

  @Test
  void studentPagesNeedStudent() {
    assertEquals(new Restricted(Role.STUDENT), AuthFilter.accessFor("/SendRequest.jsp"));
  }

  @Test
  void unlistedPagesAreRefused() {
    assertInstanceOf(Unknown.class, AuthFilter.accessFor("/diagnostic.jsp"));
    assertInstanceOf(Unknown.class, AuthFilter.accessFor(null));
  }

  @Test
  void everyJspInTheAppIsClassified() throws IOException {
    try (Stream<Path> files = Files.list(Path.of("src/main/webapp"))) {
      List<String> unknown = files
          .map(path -> path.getFileName().toString())
          .filter(name -> name.endsWith(".jsp"))
          .filter(name -> AuthFilter.accessFor("/" + name) instanceof Unknown)
          .toList();
      assertEquals(List.of(), unknown);
    }
  }
}
