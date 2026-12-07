<%@page import="com.nttdatacasestudy.dao.CourseDAO"%>
<%@page import="com.nttdatacasestudy.dto.Course"%>
<%@page import="com.nttdatacasestudy.daoimpl.CourseDAOImpl"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%
	String coursename = request.getParameter("coursename");
	boolean added = false;
	if (coursename != null && !coursename.isBlank() && coursename.strip().length() <= 20)
	{
		Course course = new Course();
		course.setCourseName(coursename.strip());
		course.setInstituteID((Integer) session.getAttribute("instituteid"));
		CourseDAO coursedao = new CourseDAOImpl();
		added = coursedao.addNewCourse(course);
	}
	response.sendRedirect(added ? "AddCourseSuccess.jsp" : "AddCourseFailure.jsp");
%>
