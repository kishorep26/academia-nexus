<%@page import="com.nttdatacasestudy.dao.InstituteDAO"%>
<%@page import="com.nttdatacasestudy.daoimpl.InstituteDAOImpl"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/head.jspf" %>
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta charset="UTF-8">
<title>Delete Institute</title>
</head>
<body>
<%
	int instituteid = Integer.parseInt(request.getParameter("instituteid"));

	InstituteDAO institutedao = new InstituteDAOImpl();
	
	if(institutedao.deleteInstitute(instituteid))
	{
		response.sendRedirect("Delete_Success.jsp");
	}
	else
	{
		response.sendRedirect("Delete_Failure.jsp");
	}
%>

</body>
</html>