<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
<%@ include file="/WEB-INF/head.jspf" %>
<meta name="description" content="Sign in as an institute to manage courses, faculty and admission requests in the Academia Nexus demo.">
<meta name="author" content="Kishore Prashanth">
<link rel="canonical" href="https://academia-nexus-8u6b.onrender.com/InstituteLogin.jsp">
<meta property="og:type" content="website">
<meta property="og:site_name" content="Academia Nexus">
<meta property="og:title" content="Institute sign-in, Academia Nexus">
<meta property="og:description" content="Sign in as an institute to manage courses, faculty and admission requests in the Academia Nexus demo.">
<meta property="og:url" content="https://academia-nexus-8u6b.onrender.com/InstituteLogin.jsp">
<meta property="og:image" content="https://academia-nexus-8u6b.onrender.com/og.png">
<meta property="og:image:width" content="1200">
<meta property="og:image:height" content="630">
<meta property="og:image:alt" content="Academia Nexus. A demo of a training institute management system, written in Java.">
<meta name="twitter:card" content="summary_large_image">
<meta name="twitter:title" content="Institute sign-in, Academia Nexus">
<meta name="twitter:description" content="Sign in as an institute to manage courses, faculty and admission requests in the Academia Nexus demo.">
<meta name="twitter:image" content="https://academia-nexus-8u6b.onrender.com/og.png">
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Institute sign-in, Academia Nexus</title>

        <!-- Google Fonts -->
        <link
            href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&family=Playfair+Display:wght@700&display=swap"
            rel="stylesheet">

        <!-- Bootstrap CSS -->
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

        <!-- Font Awesome -->
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

        <style>
            :root {
                --primary-color: #1e40af;
                --secondary-color: #0ea5e9;
                --accent-color: #10b981;
                --dark-blue: #1e3a8a;
            }

            * {
                margin: 0;
                padding: 0;
                box-sizing: border-box;
            }

            body {
                font-family: 'Inter', sans-serif;
                background: linear-gradient(135deg, #059669 0%, #047857 100%);
                min-height: 100vh;
                display: flex;
                align-items: center;
                justify-content: center;
                padding: 20px;
            }

            .login-container {
                background: white;
                border-radius: 24px;
                box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
                overflow: hidden;
                max-width: 1000px;
                width: 100%;
            }

            .login-image {
                background: linear-gradient(135deg, rgba(5, 150, 105, 0.95), rgba(4, 120, 87, 0.95)), url('images/institute-login.jpeg');
                background-size: cover;
                background-position: center;
                padding: 60px 40px;
                color: white;
                display: flex;
                flex-direction: column;
                justify-content: center;
                min-height: 600px;
            }

            .login-image h2 {
                font-family: 'Playfair Display', serif;
                font-size: 2.5rem;
                margin-bottom: 1rem;
            }

            .login-image p {
                font-size: 1.1rem;
                opacity: 0.9;
                line-height: 1.6;
            }

            .login-form {
                padding: 60px 50px;
            }

            .login-header {
                text-align: center;
                margin-bottom: 2rem;
            }

            .login-icon {
                width: 80px;
                height: 80px;
                background: linear-gradient(135deg, #059669, #047857);
                border-radius: 20px;
                display: flex;
                align-items: center;
                justify-content: center;
                margin: 0 auto 1.5rem;
                font-size: 2rem;
                color: white;
            }

            .login-header h1 {
                font-family: 'Playfair Display', serif;
                font-size: 2rem;
                color: #1f2937;
                margin-bottom: 0.5rem;
            }

            .login-header p {
                color: #6b7280;
                font-size: 1rem;
            }

            .form-label {
                font-weight: 600;
                color: #374151;
                margin-bottom: 0.5rem;
            }

            .form-control {
                padding: 0.875rem 1rem;
                border: 2px solid #e5e7eb;
                border-radius: 12px;
                font-size: 1rem;
                transition: all 0.3s ease;
            }

            .form-control:focus {
                border-color: #059669;
                box-shadow: 0 0 0 4px rgba(5, 150, 105, 0.1);
            }

            .btn-login {
                background: linear-gradient(135deg, #059669, #047857);
                color: white;
                border: none;
                padding: 1rem;
                border-radius: 12px;
                font-weight: 600;
                font-size: 1.1rem;
                width: 100%;
                margin-top: 1.5rem;
                transition: all 0.3s ease;
            }

            .btn-login:hover {
                transform: translateY(-2px);
                box-shadow: 0 10px 30px rgba(5, 150, 105, 0.3);
            }

            .register-link {
                text-align: center;
                margin-top: 1.5rem;
                color: #6b7280;
            }

            .register-link a {
                color: #059669;
                text-decoration: none;
                font-weight: 600;
            }

            .register-link a:hover {
                text-decoration: underline;
            }

            .back-home {
                text-align: center;
                margin-top: 1rem;
            }

            .back-home a {
                color: #6b7280;
                text-decoration: none;
                font-size: 0.9rem;
            }

            .back-home a:hover {
                color: #059669;
            }

            @media (max-width: 768px) {
                .login-image {
                    display: none;
                }

                .login-form {
                    padding: 40px 30px;
                }
            }
        </style>
    </head>

    <body>
        <div class="login-container">
            <div class="row g-0">
                <div class="col-lg-5">
                    <div class="login-image">
                        <h2>Institute Portal</h2>
                        <p>Manage courses, faculty and admission requests.</p>
                        <div class="mt-4">
                            <i class="fas fa-check-circle me-2"></i> Manage Course Offerings<br>
                            <i class="fas fa-check-circle me-2"></i> Add & Update Faculty<br>
                            <i class="fas fa-check-circle me-2"></i> Review Admission Requests<br>
                            <i class="fas fa-check-circle me-2"></i> View Student Feedback
                        </div>
                    </div>
                </div>

                <div class="col-lg-7">
                    <div class="login-form">
                        <div class="login-header">
                            <div class="login-icon">
                                <i class="fas fa-building"></i>
                            </div>
                            <h1>Institute Login</h1>
                            <p>Access your institute management portal</p>
                        </div>

                        <form method="post" action="ValidateInstitute.jsp">
                            <div class="mb-3">
                                <label for="instituteid" class="form-label">Institute ID</label>
                                <input type="number" class="form-control" id="instituteid" name="instituteid"
                                    placeholder="Enter institute ID" required>
                            </div>

                            <div class="mb-3">
                                <label for="institutepassword" class="form-label">Password</label>
                                <input type="password" class="form-control" id="institutepassword"
                                    name="institutepassword" placeholder="Enter institute password" required>
                            </div>

                            <button type="submit" class="btn-login">
                                <i class="fas fa-sign-in-alt me-2"></i> Sign In
                            </button>
                        </form>

                        <div class="register-link">
                            New institute? <a href="InstituteRegistration.jsp">Register here</a>
                        </div>

                        <div class="back-home">
                            <a href="index.jsp"><i class="fas fa-arrow-left me-1"></i> Back to Home</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>

    </html>