<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
      <%@page import = "com.nttdatacasestudy.dto.Admin" %>
     <%@page import = "com.nttdatacasestudy.dao.AdminDAO" %>
     <%@page import = "com.nttdatacasestudy.daoimpl.AdminDAOImpl" %>
     <%@page import = "com.nttdatacasestudy.security.AdminAccess" %>
    
    
<!DOCTYPE html>
<html lang="en">
<head>
<%@ include file="/WEB-INF/head.jspf" %>
<meta charset="UTF-8">
<title>Validate Admin</title>
<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
  <script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js"></script>
  <script src="resources/sweetalert2.all.js" type="text/javascript"></script>
	<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
</head>
<body><div class = "container">


<%

	String adminId = request.getParameter("adminid");

	String adminPassword = request.getParameter("adminpassword");

   Admin admin = new Admin(adminId, adminPassword);
  
  AdminDAO adminDao = new AdminDAOImpl();
	
if(adminDao.validateAdminForLogin(admin))
{
	session = request.getSession();
	request.changeSessionId();
	session.setAttribute("adminid" , adminId);
	response.sendRedirect("AdminDashboard.jsp");
}
	else{
		if (AdminAccess.current().isEnabled()) {
%>	

<script>
$(document).ready(function(){
swal ( 'Academia Nexus Says' ,  'Please Enter Valid Credentials!!' ,'error');
});
</script>
<%
		}
%>
<jsp:include page = "AdminLogin.jsp"></jsp:include>
	
<%   
	}
%>



</div>

</body>
</html>