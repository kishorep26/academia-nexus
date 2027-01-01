<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <!DOCTYPE html>
  <html lang="en">

  <head>
<%@ include file="/WEB-INF/head.jspf" %>
<meta name="description" content="A demo of a training institute management system in Java. Admins, institutes and students each sign in to manage courses, faculty, admission requests and feedback.">
<meta name="author" content="Kishore Prashanth">
<link rel="canonical" href="https://academia-nexus-8u6b.onrender.com/">
<meta property="og:type" content="website">
<meta property="og:site_name" content="Academia Nexus">
<meta property="og:title" content="Academia Nexus: Training Institute Management System">
<meta property="og:description" content="A demo of a training institute management system in Java. Admins, institutes and students each sign in to manage courses, faculty, admission requests and feedback.">
<meta property="og:url" content="https://academia-nexus-8u6b.onrender.com/">
<meta property="og:image" content="https://academia-nexus-8u6b.onrender.com/og.png">
<meta property="og:image:width" content="1200">
<meta property="og:image:height" content="630">
<meta property="og:image:alt" content="Academia Nexus. A demo of a training institute management system, written in Java.">
<meta name="twitter:card" content="summary_large_image">
<meta name="twitter:title" content="Academia Nexus: Training Institute Management System">
<meta name="twitter:description" content="A demo of a training institute management system in Java. Admins, institutes and students each sign in to manage courses, faculty, admission requests and feedback.">
<meta name="twitter:image" content="https://academia-nexus-8u6b.onrender.com/og.png">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Academia Nexus: Training Institute Management System</title>

    <!-- Google Fonts -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link
      href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800&family=Playfair+Display:wght@700;900&display=swap"
      rel="stylesheet">

    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <style>
      :root {
        --primary-color: #1e40af;
        --secondary-color: #0ea5e9;
        --accent-color: #f59e0b;
        --dark-blue: #1e3a8a;
        --light-blue: #dbeafe;
        --text-dark: #1f2937;
        --text-light: #6b7280;
        --bg-light: #f9fafb;
      }

      * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
      }

      body {
        font-family: 'Inter', sans-serif;
        color: var(--text-dark);
        line-height: 1.6;
        overflow-x: hidden;
      }

      h1,
      h2,
      h3,
      h4,
      h5,
      h6 {
        font-family: 'Playfair Display', serif;
        font-weight: 700;
      }

      /* Navigation */
      .navbar {
        background: linear-gradient(135deg, var(--primary-color) 0%, var(--dark-blue) 100%);
        padding: 1rem 0;
        box-shadow: 0 2px 20px rgba(0, 0, 0, 0.1);
      }

      .navbar-brand {
        font-family: 'Playfair Display', serif;
        font-size: 1.8rem;
        font-weight: 900;
        color: white !important;
        display: flex;
        align-items: center;
        gap: 0.5rem;
      }

      .navbar-brand i {
        font-size: 2rem;
      }

      .nav-link {
        color: rgba(255, 255, 255, 0.9) !important;
        font-weight: 500;
        margin: 0 0.5rem;
        transition: all 0.3s ease;
        position: relative;
      }

      .nav-link:hover {
        color: white !important;
        transform: translateY(-2px);
      }

      .nav-link::after {
        content: '';
        position: absolute;
        bottom: -5px;
        left: 50%;
        transform: translateX(-50%);
        width: 0;
        height: 2px;
        background: var(--accent-color);
        transition: width 0.3s ease;
      }

      .nav-link:hover::after {
        width: 80%;
      }

      /* Hero Section */
      .hero-section {
        background: linear-gradient(135deg, var(--primary-color) 0%, var(--dark-blue) 100%);
        color: white;
        padding: 100px 0 80px;
        position: relative;
        overflow: hidden;
      }

      .hero-section::before {
        content: '';
        position: absolute;
        top: 0;
        left: 0;
        right: 0;
        bottom: 0;
        background: url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1440 320"><path fill="rgba(255,255,255,0.05)" d="M0,96L48,112C96,128,192,160,288,160C384,160,480,128,576,122.7C672,117,768,139,864,138.7C960,139,1056,117,1152,101.3C1248,85,1344,75,1392,69.3L1440,64L1440,320L1392,320C1344,320,1248,320,1152,320C1056,320,960,320,864,320C768,320,672,320,576,320C480,320,384,320,288,320C192,320,96,320,48,320L0,320Z"></path></svg>');
        background-size: cover;
        opacity: 0.3;
      }

      .hero-content {
        position: relative;
        z-index: 1;
      }

      .hero-title {
        font-size: 4rem;
        font-weight: 900;
        margin-bottom: 1.5rem;
        line-height: 1.2;
      }

      .hero-subtitle {
        font-size: 1.5rem;
        font-weight: 300;
        margin-bottom: 2rem;
        opacity: 0.95;
      }

      /* Features Section */
      .features-section {
        padding: 80px 0;
        background: var(--bg-light);
      }

      .section-title {
        font-size: 2.5rem;
        margin-bottom: 1rem;
        text-align: center;
      }

      .section-subtitle {
        text-align: center;
        color: var(--text-light);
        font-size: 1.1rem;
        margin-bottom: 4rem;
      }

      .feature-card {
        background: white;
        border-radius: 16px;
        padding: 2.5rem;
        text-align: center;
        transition: all 0.3s ease;
        border: 1px solid #e5e7eb;
        height: 100%;
      }

      .feature-card:hover {
        transform: translateY(-10px);
        box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
      }

      .feature-icon {
        width: 80px;
        height: 80px;
        background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
        border-radius: 20px;
        display: flex;
        align-items: center;
        justify-content: center;
        margin: 0 auto 1.5rem;
        font-size: 2rem;
        color: white;
      }

      .feature-title {
        font-size: 1.3rem;
        margin-bottom: 1rem;
        color: var(--text-dark);
      }

      .feature-description {
        color: var(--text-light);
        line-height: 1.7;
      }

      /* Login Section */
      .login-section {
        padding: 80px 0;
        background: white;
      }

      .login-card {
        background: white;
        border-radius: 20px;
        padding: 2.5rem;
        box-shadow: 0 10px 40px rgba(0, 0, 0, 0.08);
        transition: all 0.3s ease;
        border: 2px solid transparent;
        height: 100%;
      }

      .login-card:hover {
        transform: translateY(-5px);
        border-color: var(--primary-color);
        box-shadow: 0 20px 60px rgba(30, 64, 175, 0.15);
      }

      .login-icon {
        width: 100px;
        height: 100px;
        background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        margin: 0 auto 1.5rem;
        font-size: 2.5rem;
        color: white;
      }

      .login-title {
        font-size: 1.8rem;
        margin-bottom: 0.5rem;
        color: var(--text-dark);
      }

      .login-description {
        color: var(--text-light);
        margin-bottom: 2rem;
      }

      .login-btn {
        background: linear-gradient(135deg, var(--primary-color), var(--secondary-color));
        color: white;
        border: none;
        padding: 1rem 2rem;
        border-radius: 50px;
        font-weight: 600;
        font-size: 1.1rem;
        transition: all 0.3s ease;
        width: 100%;
      }

      .login-btn:hover {
        transform: translateY(-2px);
        box-shadow: 0 10px 30px rgba(30, 64, 175, 0.3);
        background: linear-gradient(135deg, var(--dark-blue), var(--primary-color));
      }

      /* Footer */
      .footer {
        background: linear-gradient(135deg, var(--dark-blue) 0%, #0f172a 100%);
        color: white;
        padding: 60px 0 30px;
      }

      .footer-links {
        display: flex;
        gap: 2rem;
        justify-content: center;
        margin-bottom: 2rem;
      }

      .footer-link {
        color: rgba(255, 255, 255, 0.8);
        text-decoration: none;
        transition: all 0.3s ease;
      }

      .footer-link:hover {
        color: white;
        transform: translateY(-2px);
      }

      .copyright {
        text-align: center;
        opacity: 0.7;
        font-size: 0.9rem;
      }

      /* Responsive */
      @media (max-width: 768px) {
        .hero-title {
          font-size: 2.5rem;
        }

        .hero-subtitle {
          font-size: 1.2rem;
        }

        .section-title {
          font-size: 2rem;
        }
      }
    </style>
  </head>

  <body>
    <!-- Navigation -->
    <nav class="navbar navbar-expand-lg navbar-dark sticky-top">
      <div class="container">
        <a class="navbar-brand" href="/">
          <i class="fas fa-graduation-cap"></i>
          <div>
            Academia Nexus
          </div>
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
          <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
          <ul class="navbar-nav ms-auto">
            <li class="nav-item">
              <a class="nav-link" href="#features">What it does</a>
            </li>
            <li class="nav-item">
              <a class="nav-link" href="#login">Sign in</a>
            </li>
            <li class="nav-item">
              <a class="nav-link" href="https://github.com/kishorep26/academia-nexus">Source code</a>
            </li>
          </ul>
        </div>
      </div>
    </nav>

    <!-- Hero Section -->
    <section class="hero-section">
      <div class="container">
        <div class="row align-items-center">
          <div class="col-lg-8 hero-content">
            <h1 class="hero-title">Training institute management</h1>
            <p class="hero-subtitle">A web application in which admins, institutes and students each sign in to their own
              area to manage courses and faculty, send and decide admission requests, and leave feedback.</p>
            <p><strong>This is a demo project.</strong> There is no real institute behind it. You can register with made-up
              details; please do not enter real personal information.</p>
          </div>
        </div>
      </div>
    </section>

    <!-- Features Section -->
    <section class="features-section" id="features">
      <div class="container">
        <h2 class="section-title">What each role can do</h2>
        <p class="section-subtitle">Three kinds of account, each limited to its own pages</p>

        <div class="row g-4">
          <div class="col-lg-4 col-md-6">
            <div class="feature-card">
              <div class="feature-icon">
                <i class="fas fa-user-shield"></i>
              </div>
              <h3 class="feature-title">Admin</h3>
              <p class="feature-description">See all institutes, students and feedback, and delete an institute.</p>
            </div>
          </div>

          <div class="col-lg-4 col-md-6">
            <div class="feature-card">
              <div class="feature-icon">
                <i class="fas fa-building"></i>
              </div>
              <h3 class="feature-title">Institute</h3>
              <p class="feature-description">Add courses and faculty, see students, and accept or reject admission requests.</p>
            </div>
          </div>

          <div class="col-lg-4 col-md-6">
            <div class="feature-card">
              <div class="feature-icon">
                <i class="fas fa-user-graduate"></i>
              </div>
              <h3 class="feature-title">Student</h3>
              <p class="feature-description">Register, send an admission request for a course, see the decision, and leave feedback.</p>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- Login Section -->
    <section class="login-section" id="login">
      <div class="container">
        <h2 class="section-title">Sign in</h2>
        <p class="section-subtitle">Choose a role. Institutes and students can also register.</p>

        <div class="row g-4 justify-content-center">
          <div class="col-lg-4 col-md-6">
            <div class="login-card text-center">
              <div class="login-icon">
                <i class="fas fa-user-shield"></i>
              </div>
              <h3 class="login-title">Admin</h3>
              <p class="login-description">See institutes, students and feedback</p>
              <a href="AdminLogin.jsp" style="text-decoration: none;">
                <button class="login-btn">Admin Login</button>
              </a>
            </div>
          </div>

          <div class="col-lg-4 col-md-6">
            <div class="login-card text-center">
              <div class="login-icon">
                <i class="fas fa-building"></i>
              </div>
              <h3 class="login-title">Institute</h3>
              <p class="login-description">Manage courses, faculty, and student admissions</p>
              <a href="InstituteLogin.jsp" style="text-decoration: none;">
                <button class="login-btn">Institute Portal</button>
              </a>
            </div>
          </div>

          <div class="col-lg-4 col-md-6">
            <div class="login-card text-center">
              <div class="login-icon">
                <i class="fas fa-user-graduate"></i>
              </div>
              <h3 class="login-title">Student</h3>
              <p class="login-description">Request admission and see the decision</p>
              <a href="StudentLogin.jsp" style="text-decoration: none;">
                <button class="login-btn">Student Portal</button>
              </a>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- Footer -->
    <footer class="footer" id="footer">
      <div class="container">
        <div class="footer-links">
          <a href="https://github.com/kishorep26/academia-nexus" class="footer-link">Source code</a>
          <a href="https://github.com/kishorep26/academia-nexus/blob/main/LICENSE" class="footer-link">MIT licence</a>
          <a href="https://kishore-prashanth.vercel.app/" class="footer-link">Portfolio</a>
        </div>

        <div class="copyright">
          <p>Academia Nexus, a demo project made by Kishore Prashanth.</p>
        </div>
      </div>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
  </body>

  </html>