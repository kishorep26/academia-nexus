<%@page import="com.nttdatacasestudy.daoimpl.AdmissionRequestDAOImpl"%>
<%@page import="com.nttdatacasestudy.dao.AdmissionRequestDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/head.jspf" %>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta charset="UTF-8">
<title>Set Response</title>
</head>
<body>
<%
String userid = request.getParameter("userid");
boolean status = true;

AdmissionRequestDAO admissiondao = new AdmissionRequestDAOImpl();

if(admissiondao.updateAdmissionRequestStatus(userid, status))
{
	response.sendRedirect("RequestSuccess.jsp");
}
else
{
	response.sendRedirect("RequestFailure.jsp");
}

%>
</body>
</html>