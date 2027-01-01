<%@page import="com.nttdatacasestudy.web.Html"%>
<%@page import="com.nttdatacasestudy.dto.RequestNResponse"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="com.nttdatacasestudy.dao.AdmissionRequestDAO"%>  
<%@page import="com.nttdatacasestudy.daoimpl.AdmissionRequestDAOImpl"%>    
    
<!DOCTYPE html>
<html lang="en">
	<head>
<meta charset="UTF-8">
<%@ include file="/WEB-INF/head.jspf" %>
	<title>View Requests</title>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
			  <meta name="viewport" content="width=device-width, initial-scale=1">        
	        <link rel="stylesheet" href="https://fonts.googleapis.com/css?family=Roboto|Varela+Round">
	        <link rel="stylesheet" href="https://fonts.googleapis.com/icon?family=Material+Icons">
	        <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/font-awesome/4.7.0/css/font-awesome.min.css">
	        <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
	        <link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/1.11.3/css/jquery.dataTables.min.css" />
			<script type="text/javascript" src="https://code.jquery.com/jquery-3.5.1.js" ></script>
			<script type="text/javascript" src="https://cdn.datatables.net/1.11.3/js/jquery.dataTables.min.js"></script>
	</head>
	<body>
         <div class="container">
        <div class="table-wrapper">
            <div class="table-title">
                <div class="row">
                    <div class="col-sm-12" style="text-align:center;">
                        <h2> Displaying Request Details</h2><br>
                    </div>
                </div>
            </div>
            <table class="display" id="myTable" style="width:100%" >
                <thead>
                    <tr>
                        <th>Request ID</th>
                        <th>User ID</th>
                        <th>Student Name</th>
                        <th>Institute ID</th>
                        <th>Institute Name</th>
                        <th>Course ID</th>
                        <th>Course Name</th>
                        <th>Seats Available</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                            AdmissionRequestDAO admissionrequestdao = new AdmissionRequestDAOImpl();
                            
                    		int instituteid = (Integer)session.getAttribute("instituteid");
                   
                            List<RequestNResponse> reqres = admissionrequestdao.mapViewRequestRecord(instituteid);

                            if(reqres.size() > 0)
                            {
                            for (RequestNResponse i : reqres) 
                            {
                    %>
                    <tr>

                        <td><%=Html.escape(i.getRequestID())%></td>
                        <td><%=Html.escape(i.getUserID())%></td>
                        <td><%=Html.escape(i.getStudentName())%></td>
                        <td><%=Html.escape(i.getInstituteID())%></td>
                        <td><%=Html.escape(i.getInstituteName())%></td>
                        <td><%=Html.escape(i.getCourseID())%></td>
                        <td><%=Html.escape(i.getCourseName())%></td>
                        <td><%=Html.escape(i.getSeats())%></td>
                        <%}
                            }%>
                            </tbody>
       </table>
                </div>
         </div>
<script>
$(function() {
$("#myTable").dataTable(
	{
		"pagingType": "full_numbers"
	}	
		);
});
</script>
<div class="col-md-12 text-center">
       <button type="button" class="btn btn-dark btn-secondary"><a href="InstituteDashboard.jsp"> Back </a></button>
</div>
</body>
</html>