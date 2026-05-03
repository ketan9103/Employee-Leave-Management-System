<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%
    String error = (String) request.getAttribute("error");
%>

<!doctype html>
<html class="no-js" lang="en">

<head>
    <meta charset="utf-8">
    <meta http-equiv="x-ua-compatible" content="ie=edge">
    <title>Employee Leave Management System</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link rel="shortcut icon" type="image/png" href="assets/images/icon/favicon.ico">
    <link rel="stylesheet" href="assets/css/bootstrap.min.css">
    <link rel="stylesheet" href="assets/css/font-awesome.min.css">
    <link rel="stylesheet" href="assets/css/themify-icons.css">
    <link rel="stylesheet" href="assets/css/metisMenu.css">
    <link rel="stylesheet" href="assets/css/owl.carousel.min.css">
    <link rel="stylesheet" href="assets/css/slicknav.min.css">

    <link rel="stylesheet" href="assets/css/typography.css">
    <link rel="stylesheet" href="assets/css/default-css.css">
    <link rel="stylesheet" href="assets/css/styles.css">
    <link rel="stylesheet" href="assets/css/responsive.css">

    <script src="assets/js/vendor/modernizr-2.8.3.min.js"></script>
</head>

<body>

<!-- preloader -->
<div id="preloader">
    <div class="loader"></div>
</div>

<!-- login area -->
<div class="login-area login-s2">
    <div class="container">
        <div class="login-box ptb--100">

            <form method="POST" action="employeeLogin">

                <div class="login-form-head">
                    <h4>Employee Login Panel</h4>
                    <p>Employee Leave Management System</p>

                    <% if (error != null) { %>
                        <div class="errorWrap">
                            <strong>Error</strong> : <%= error %>
                        </div>
                    <% } %>

                </div>

                <div class="login-form-body">

                    <div class="form-gp">
                        <label>Email address</label>
                        <input type="email" id="useremail" name="useremail" autocomplete="off" required>
                        <i class="ti-email"></i>
                    </div>

                    <div class="form-gp">
                        <label>Password</label>
                        <input type="password" id="password" name="password" autocomplete="off" required>
                        <i class="ti-lock"></i>
                    </div>

                    <div class="row mb-4 rmber-area">
                        <div class="col-6">
                            <div class="custom-control custom-checkbox mr-sm-2">
                                <input type="checkbox" class="custom-control-input" id="customControlAutosizing">
                                <label class="custom-control-label" for="customControlAutosizing">
                                    Remember Me
                                </label>
                            </div>
                        </div>

                        <div class="col-6 text-right">
                            <a href="password-recovery.jsp">Forgot Password?</a>
                        </div>
                    </div>

                    <div class="submit-btn-area">
                        <button id="form_submit" type="submit">
                            Login <i class="ti-arrow-right"></i>
                        </button>
                    </div>

                    <div class="form-footer text-center mt-5">
                        <p class="text-muted">
                            <a href="admin/index.jsp">Go to Admin Panel</a>
                        </p>
                    </div>

                </div>
            </form>

        </div>
    </div>
</div>

<!-- scripts -->
<script src="assets/js/vendor/jquery-2.2.4.min.js"></script>
<script src="assets/js/popper.min.js"></script>
<script src="assets/js/bootstrap.min.js"></script>
<script src="assets/js/owl.carousel.min.js"></script>
<script src="assets/js/metisMenu.min.js"></script>
<script src="assets/js/jquery.slimscroll.min.js"></script>
<script src="assets/js/jquery.slicknav.min.js"></script>

<script src="assets/js/plugins.js"></script>
<script src="assets/js/scripts.js"></script>

</body>
</html>