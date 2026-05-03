<%@ page import="java.util.*" %>

<%
    String error = (String) request.getAttribute("error");
    String msg = (String) request.getAttribute("msg");
    String step = (String) request.getAttribute("step");
%>

<!doctype html>
<html class="no-js" lang="en">

<head>
    <meta charset="utf-8">
    <title>Employee Leave Management System</title>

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
</head>

<body>

<div id="preloader">
    <div class="loader"></div>
</div>

<div class="login-area login-s2">
    <div class="container">

        <!-- ALERT -->
        <% if (error != null) { %>
            <div class="alert alert-danger alert-dismissible fade show">
                <strong>Info:</strong> <%= error %>
            </div>
        <% } else if (msg != null) { %>
            <div class="alert alert-success alert-dismissible fade show">
                <strong>Info:</strong> <%= msg %>
            </div>
        <% } %>

        <div class="login-box ptb--100">

            <!-- STEP 1 -->
            <% if (step == null) { %>

            <form method="POST" action="${pageContext.request.contextPath}/recoverPassword">

                <input type="hidden" name="action" value="verify">

                <div class="login-form-head">
                    <h4>Recover Your Password</h4>
                    <p>Please provide your employee details for recovery.</p>
                </div>

                <div class="login-form-body">

                    <div class="form-gp">
                        <label>Email address</label>
                        <input type="email" name="emailid" required>
                        <i class="ti-email"></i>
                    </div>

                    <div class="form-gp">
                        <label>Employee ID</label>
                        <input type="text" name="empid" required>
                        <i class="ti-id-badge"></i>
                    </div>

                    <div class="submit-btn-area">
                        <button type="submit">
                            PROCEED FOR RECOVERY <i class="ti-arrow-right"></i>
                        </button>
                    </div>

                    <div class="form-footer text-center mt-5">
                        <p class="text-muted">
                            Have an Account?
                            <a href="${pageContext.request.contextPath}/index.jsp">Login Now</a>
                        </p>
                    </div>

                </div>
            </form>

            <% } else { %>

            <!-- STEP 2 -->
            <form method="POST" action="${pageContext.request.contextPath}/recoverPassword">

                <input type="hidden" name="action" value="change">

                <div class="login-form-head">
                    <h4>Set New Password</h4>
                </div>

                <div class="login-form-body">

                    <div class="form-gp">
                        <label>Enter New Password</label>
                        <input type="password" name="newpassword" required>
                        <i class="ti-key"></i>
                    </div>

                    <div class="form-gp">
                        <label>Confirm Password</label>
                        <input type="password" name="confirmpassword" required>
                        <i class="ti-key"></i>
                    </div>

                    <div class="submit-btn-area">
                        <button type="submit">
                            DONE <i class="ti-arrow-right"></i>
                        </button>
                    </div>

                </div>
            </form>

            <% } %>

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