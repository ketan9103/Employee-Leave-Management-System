<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!doctype html>
<html class="no-js" lang="en">

<head>
    <meta charset="utf-8">
    <title>Employee Leave Management System</title>

    <!-- CSS (UNCHANGED) -->
    <link rel="shortcut icon" type="image/png" href="${pageContext.request.contextPath}/assets/images/icon/favicon.ico">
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

<div class="page-container">

    <!-- Sidebar -->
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
                <ul class="metismenu">

                    <li>
                        <a href="${pageContext.request.contextPath}/applyLeave">
                            <i class="ti-user"></i> Apply Leave
                        </a>
                    </li>

                    <li>
                        <a href="${pageContext.request.contextPath}/leaveHistory">
                            <i class="ti-agenda"></i> View My Leave History
                        </a>
                    </li>

                </ul>
            </nav>
        </div>
    </div>

    <!-- Main Content -->
    <div class="main-content">

        <!-- Header -->
        <div class="header-area">
            <div class="row align-items-center">
                <div class="col-md-6">
                    <div class="nav-btn"><span></span><span></span><span></span></div>
                </div>
            </div>
        </div>

        <!-- Page Title -->
        <div class="page-title-area">
            <div class="row align-items-center">
                <div class="col-sm-6">
                    <h4>My Profile</h4>
                </div>
                <div class="col-sm-6">
                    <jsp:include page="/includes/employee-profile-section.jsp"/>
                </div>
            </div>
        </div>

        <!-- MAIN FORM -->
        <div class="main-content-inner">
            <div class="row">
                <div class="col-lg-6">

                    <!-- Alerts -->
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger">${error}</div>
                    </c:if>

                    <c:if test="${not empty msg}">
                        <div class="alert alert-success">${msg}</div>
                    </c:if>

                    <div class="card">
                        <form method="post" action="${pageContext.request.contextPath}/myProfile">

                            <div class="card-body">
                                <h4 class="header-title">Update My Profile</h4>

                                <!-- First Name -->
                                <div class="form-group">
                                    <label>First Name</label>
                                    <input class="form-control" name="firstName"
                                           value="${employee.firstName}" required>
                                </div>

                                <!-- Last Name -->
                                <div class="form-group">
                                    <label>Last Name</label>
                                    <input class="form-control" name="lastName"
                                           value="${employee.lastName}" required>
                                </div>

                                <!-- Email -->
                                <div class="form-group">
                                    <label>Email</label>
                                    <input class="form-control" value="${employee.email}" readonly>
                                </div>

                                <!-- Gender -->
                                <div class="form-group">
                                    <label>Gender</label>
                                    <select class="custom-select" name="gender">
                                        <option value="${employee.gender}">
                                            ${employee.gender}
                                        </option>
                                        <option>Male</option>
                                        <option>Female</option>
                                        <option>Other</option>
                                    </select>
                                </div>

                                <!-- DOB -->
                                <div class="form-group">
                                    <label>D.O.B</label>
                                    <input class="form-control" type="date" name="dob"
                                           value="${employee.dob}">
                                </div>

                                <!-- Phone -->
                                <div class="form-group">
                                    <label>Contact Number</label>
                                    <input class="form-control" name="mobileno"
                                           value="${employee.phoneNumber}" required>
                                </div>

                                <!-- Employee ID -->
                                <div class="form-group">
                                    <label>Employee ID</label>
                                    <input class="form-control" value="${employee.empId}" readonly>
                                </div>

                                <!-- Country -->
                                <div class="form-group">
                                    <label>Country</label>
                                    <input class="form-control" name="country"
                                           value="${employee.country}">
                                </div>

                                <!-- Address -->
                                <div class="form-group">
                                    <label>Address</label>
                                    <input class="form-control" name="address"
                                           value="${employee.address}">
                                </div>

                                <!-- City -->
                                <div class="form-group">
                                    <label>City</label>
                                    <input class="form-control" name="city"
                                           value="${employee.city}">
                                </div>

                                <!-- Department -->
                                <div class="form-group">
                                    <label>Selected Department</label>
                                    <select class="custom-select" name="department">

                                        <option value="${employee.department}">
                                            ${employee.department}
                                        </option>

                                        <c:forEach var="dept" items="${departments}">
                                            <option value="${dept}">${dept}</option>
                                        </c:forEach>

                                    </select>
                                
                                
                                </div>

                                <button class="btn btn-primary" type="submit">
                                    MAKE CHANGES
                                </button>
                                
                            </div>
                        </form>
                    </div>

                </div>
            </div>
        </div>

    </div>

    <!-- Footer -->
    <jsp:include page="/includes/footer.jsp"/>

</div>

<!-- JS (UNCHANGED) -->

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