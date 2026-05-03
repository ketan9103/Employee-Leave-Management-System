<%@ page import="java.util.*" %>

<%
    if (session.getAttribute("emplogin") == null) {
        response.sendRedirect("../index.jsp");
        return;
    }

    String msg = (String) request.getAttribute("msg");
    String error = (String) request.getAttribute("error");
%>

<!doctype html>
<html class="no-js" lang="en">

<head>
    <meta charset="utf-8">
    <title>Employee Leave Management System</title>

    <link rel="shortcut icon" href="${pageContext.request.contextPath}/assets/images/icon/favicon.ico">

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/font-awesome.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/themify-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/metisMenu.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/owl.carousel.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/slicknav.min.css">

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/typography.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/default-css.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/responsive.css">

    <script src="${pageContext.request.contextPath}/assets/js/vendor/modernizr-2.8.3.min.js"></script>
</head>

<body>

<!-- PRELOADER -->
<div id="preloader">
    <div class="loader"></div>
</div>

<div class="page-container">

    <!-- SIDEBAR -->
    <div class="sidebar-menu">
        <div class="sidebar-header">
            <div class="logo">
                <a href="${pageContext.request.contextPath}/applyLeave">
                    <img src="${pageContext.request.contextPath}/assets/images/icon/logo.png" alt="logo">
                </a>
            </div>
        </div>

        <div class="main-menu">
            <nav>
                <ul class="metismenu" id="menu">

                    <li>
                        <a href="${pageContext.request.contextPath}/applyLeave">
                            <i class="ti-user"></i>
                            <span>Apply Leave</span>
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}/leaveHistory">
                            <i class="ti-agenda"></i>
                            <span>View My Leave History</span>
                        </a>
                    </li>

                </ul>
            </nav>
        </div>
    </div>

    <!-- MAIN CONTENT -->
    <div class="main-content">

        <!-- HEADER -->
        <div class="header-area">
            <div class="row align-items-center">

                <div class="col-md-6 col-sm-8 clearfix">
                    <div class="nav-btn pull-left">
                        <span></span>
                        <span></span>
                        <span></span>
                    </div>
                </div>

                <div class="col-md-6 col-sm-4 clearfix">
                    <ul class="notification-area pull-right">
                        <li id="full-view"><i class="ti-fullscreen"></i></li>
                        <li id="full-view-exit"><i class="ti-zoom-out"></i></li>
                    </ul>
                </div>

            </div>
        </div>

        <!-- PAGE TITLE -->
        <div class="page-title-area">
            <div class="row align-items-center">

                <div class="col-sm-6">
                    <div class="breadcrumbs-area clearfix">
                        <h4 class="page-title pull-left">Change Current Password</h4>
                        <ul class="breadcrumbs pull-left">
                            <li><span>Password Fields</span></li>
                        </ul>
                    </div>
                </div>

                <div class="col-sm-6 clearfix">
                    <%-- optional include --%>
                    <%-- <jsp:include page="../includes/employee-profile-section.jsp" /> --%>
                </div>

            </div>
        </div>

        <!-- CONTENT -->
        <div class="main-content-inner">
            <div class="row">
                <div class="col-lg-6 col-ml-12">

                    <div class="row">
                        <div class="col-12 mt-5">

                            <!-- ALERT -->
                            <% if (error != null) { %>
                                <div class="alert alert-danger alert-dismissible fade show">
                                    <strong>Info: </strong><%= error %>
                                    <button type="button" class="close" data-dismiss="alert">&times;</button>
                                </div>
                            <% } else if (msg != null) { %>
                                <div class="alert alert-success alert-dismissible fade show">
                                    <strong>Info: </strong><%= msg %>
                                    <button type="button" class="close" data-dismiss="alert">&times;</button>
                                </div>
                            <% } %>

                            <!-- FORM -->
                            <div class="card">
                                <form method="POST" action="${pageContext.request.contextPath}/changePassword">

                                    <div class="card-body">
                                        <h4 class="header-title">Change Password</h4>
                                        <p class="text-muted font-14 mb-4">
                                            Please fill up the form to change your current password.
                                        </p>

                                        <div class="form-group">
                                            <label>Existing Password</label>
                                            <input class="form-control" type="password"
                                                   name="password" required>
                                        </div>

                                        <div class="form-group">
                                            <label>New Password</label>
                                            <input class="form-control" type="password"
                                                   name="newpassword" required>
                                        </div>

                                        <div class="form-group">
                                            <label>Confirm Password</label>
                                            <input class="form-control" type="password"
                                                   name="confirmpassword" required>
                                        </div>

                                        <button class="btn btn-primary" type="submit">
                                            CHANGE PASSWORD
                                        </button>

                                    </div>

                                </form>
                            </div>

                        </div>
                    </div>

                </div>
            </div>
        </div>

    </div>

</div>

<!-- JS -->
<script src="${pageContext.request.contextPath}/assets/js/vendor/jquery-2.2.4.min.js"></script>
<script src="${pageContext.request.contextPath}/assets/js/popper.min.js"></script>
<script src="${pageContext.request.contextPath}/assets/js/bootstrap.min.js"></script>
<script src="${pageContext.request.contextPath}/assets/js/owl.carousel.min.js"></script>
<script src="${pageContext.request.contextPath}/assets/js/metisMenu.min.js"></script>
<script src="${pageContext.request.contextPath}/assets/js/jquery.slimscroll.min.js"></script>
<script src="${pageContext.request.contextPath}/assets/js/jquery.slicknav.min.js"></script>
<script src="${pageContext.request.contextPath}/assets/js/plugins.js"></script>
<script src="${pageContext.request.contextPath}/assets/js/scripts.js"></script>

</body>
</html>