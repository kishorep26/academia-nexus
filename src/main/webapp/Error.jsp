<%@page import="com.nttdatacasestudy.web.Html"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
<%@ include file="/WEB-INF/head.jspf" %>
<meta name="viewport" content="width=device-width, initial-scale=1">
        <meta charset="UTF-8">
        <title>Something went wrong, Academia Nexus</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.5.3/dist/css/bootstrap.min.css">
        <style>
            body {
                background-color: #f8f9fa;
                text-align: center;
                padding-top: 50px;
                font-family: "Montserrat", sans-serif;
            }

            .error-container {
                max-width: 600px;
                margin: 0 auto;
                background: white;
                padding: 40px;
                border-radius: 10px;
                box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
            }

            h1 {
                color: #dc3545;
                font-size: 3rem;
            }

            p {
                font-size: 1.2rem;
                color: #6c757d;
            }

            .btn-home {
                background-color: #082133;
                color: white;
                padding: 10px 20px;
                border-radius: 5px;
                text-decoration: none;
                margin-top: 20px;
                display: inline-block;
            }

            .btn-home:hover {
                background-color: #0d324d;
                color: white;
                text-decoration: none;
            }

        </style>
    </head>

    <body>

        <div class="error-container">
            <h1>Something went wrong</h1>
            <p>The page could not finish your request. Try again in a minute.</p>

            <a href="<%=Html.escape(request.getContextPath())%>/" class="btn-home">Home page</a>

        </div>

    </body>

    </html>