<%@page import="com.nttdatacasestudy.daoimpl.AdmissionRequestDAOImpl"%>
<%@page import="com.nttdatacasestudy.mapper.AdmissionRequestMapperImpl"%>
<%@page import="com.nttdatacasestudy.dao.AdmissionRequestDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/head.jspf" %>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta charset="UTF-8">
<title>Display response</title>
</head>
<body>

<%
	String userid = request.getParameter("userid");

	AdmissionRequestDAO admissionrequestdao = new AdmissionRequestDAOImpl();
	
	
	if(admissionrequestdao.displayResponse(userid))
	{
		response.sendRedirect("ResponseSuccess.jsp");
	}
	else
	{
		response.sendRedirect("ResponseFailure.jsp");
	}
%>


</body>
</html>