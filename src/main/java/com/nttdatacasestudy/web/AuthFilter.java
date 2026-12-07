package com.nttdatacasestudy.web;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Role-based access control for every JSP. Each page is either public or belongs to
 * exactly one role; a page that is not listed is refused (default deny), so a new page
 * has to be added here before it can be reached.
 *
 * <p>Only direct requests are filtered. Includes, forwards and error pages run inside a
 * request that has already passed this check.
 */
@WebFilter(urlPatterns = "*.jsp")
public class AuthFilter extends HttpFilter {

  private static final long serialVersionUID = 1L;

  /** A signed-in role: the session attribute set at login and the page to sign in from. */
  public enum Role {
    ADMIN("adminid", "AdminLogin.jsp"),
    INSTITUTE("instituteid", "InstituteLogin.jsp"),
    STUDENT("userid", "StudentLogin.jsp");

    private final String sessionAttribute;
    private final String loginPage;

    Role(String sessionAttribute, String loginPage) {
      this.sessionAttribute = sessionAttribute;
      this.loginPage = loginPage;
    }

    public String sessionAttribute() {
      return sessionAttribute;
    }

    public String loginPage() {
      return loginPage;
    }
  }

  private static final Set<String> PUBLIC_PAGES = Set.of(
      "index.jsp", "Error.jsp", "Logout.jsp",
      "AdminLogin.jsp", "InstituteLogin.jsp", "StudentLogin.jsp",
      "ValidateAdmin.jsp", "ValidateInstitute.jsp", "ValidateStudent.jsp",
      "InstituteRegistration.jsp", "StudentRegistration.jsp",
      "AddInstitute.jsp", "AddStudent.jsp");

  private static final Map<Role, Set<String>> ROLE_PAGES = Map.of(
      Role.ADMIN, Set.of(
          "AdminDashboard.jsp", "ViewAllFeedback.jsp", "ViewAllStudent.jsp", "ViewInstitute.jsp",
          "DeleteInstitute.jsp", "InstituteDeleted.jsp", "Delete_Success.jsp", "Delete_Failure.jsp"),
      Role.INSTITUTE, Set.of(
          "InstituteDashboard.jsp", "UpdateInstitute.jsp", "InstituteUpdate.jsp",
          "InstituteUpdateSuccess.jsp", "InstituteUpdateFailure.jsp",
          "AddNewCourse.jsp", "AddingNewCourse.jsp", "AddCourseSuccess.jsp", "AddCourseFailure.jsp",
          "AddNewFaculty.jsp", "AddingNewFaculty.jsp", "AddFacultySuccess.jsp", "AddFacultyFailure.jsp",
          "ViewFaculty.jsp", "ViewFeedback.jsp", "ViewRequest.jsp", "ViewStudent.jsp",
          "SendResponse.jsp", "Request_Accept.jsp", "Request_Reject.jsp",
          "RequestSuccess.jsp", "RequestFailure.jsp"),
      Role.STUDENT, Set.of(
          "StudentDashboard.jsp", "UpdateStudent.jsp", "StudentUpdate.jsp",
          "SendRequest.jsp", "RequestSent.jsp", "AddSuccess.jsp", "AddFailure.jsp",
          "SubmitFeedback.jsp", "AddNewFeedback.jsp", "AddFeedbackSuccess.jsp", "AddFeedbackFailure.jsp",
          "DisplayResponse.jsp", "ResponseDisplay.jsp", "ResponseSuccess.jsp", "ResponseFailure.jsp"));

  /** Outcome of checking a page: public, restricted to a role, or not a known page. */
  public sealed interface Access permits Public, Restricted, Unknown {}

  public record Public() implements Access {}

  public record Restricted(Role role) implements Access {}

  public record Unknown() implements Access {}

  /**
   * Decides who may open a page.
   *
   * @param servletPath the request's servlet path, such as {@code /AdminDashboard.jsp}
   */
  public static Access accessFor(String servletPath) {
    String page = servletPath == null ? "" : servletPath.substring(servletPath.lastIndexOf('/') + 1);
    if (PUBLIC_PAGES.contains(page)) {
      return new Public();
    }
    Optional<Role> owner = ROLE_PAGES.entrySet().stream()
        .filter(entry -> entry.getValue().contains(page))
        .map(Map.Entry::getKey)
        .findFirst();
    return owner.<Access>map(Restricted::new).orElseGet(Unknown::new);
  }

  @Override
  protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws IOException, ServletException {
    switch (accessFor(request.getServletPath())) {
      case Public p -> chain.doFilter(request, response);
      case Unknown u -> response.sendError(HttpServletResponse.SC_NOT_FOUND);
      case Restricted(Role role) -> {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute(role.sessionAttribute()) != null) {
          response.setHeader("Cache-Control", "no-store");
          chain.doFilter(request, response);
        } else {
          response.sendRedirect(request.getContextPath() + "/" + role.loginPage());
        }
      }
    }
  }
}
