<%@page import="com.nttdatacasestudy.web.Html"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="com.nttdatacasestudy.dto.DisplayFeedback"%>
<%@page import="com.nttdatacasestudy.daoimpl.FeedbackDAOImpl"%>
<%@page import="com.nttdatacasestudy.dao.FeedbackDAO"%>
<%@page import="java.util.List"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<%@ include file="/WEB-INF/head.jspf" %>
<title>View All Feedbacks</title>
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
                    <h2> Displaying Feedback Details </h2><br>
                </div>
            </div>
        </div>
      
        <table class="display" id="myTable" style="width:100%" >
            <thead>
                <tr>
                	<th>Feedback ID</th>
                	<th>Student ID</th>
                    <th>Institute ID</th>
                    <th>Institute Name</th>
                    <th>Feedback</th>
                    <th>Feedback Date</th>
                </tr>
            </thead>
            <tbody>
            <%
            FeedbackDAO feedbackdao = new FeedbackDAOImpl();
            
            List<DisplayFeedback> fedlst = feedbackdao.ViewAllFeedback();
            if(fedlst.size() > 0)
            {
            	for(DisplayFeedback f : fedlst)
            	{
            		
                  %>
                <tr>
                	<td><%=Html.escape(f.getFeedbackID())%></td>
                	<td><%=Html.escape(f.getUserID())%></td>
                	<td><%=Html.escape(f.getInstituteID())%></td>
                	<td><%=Html.escape(f.getInstituteName())%></td>
                	<td><%=Html.escape(f.getDescription())%></td>
                	<td><%=Html.escape(f.getFeedbackDate())%></td>
               	</tr>
                	<%
                }
            }
                	%>
                </tbody>
             </div>
         </div>
       </table>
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
<button type="button" class="btn btn-dark btn-secondary"><a href="AdminDashboard.jsp"> Back </a></button>
</div>
</body>
</html>