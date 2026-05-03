<%@ page import="java.util.*" %>
<%@ page import="com.lms.model.Employee" %>

<%
    if(session.getAttribute("adminlogin") == null){
        response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
        return;
    }
%>

<!doctype html>
<html class="no-js" lang="en">

<head>
    <meta charset="utf-8">
    <title>Admin Panel - Employees</title>

    <!-- CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/font-awesome.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/themify-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/metisMenu.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/owl.carousel.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/slicknav.min.css">

    <!-- DataTable CSS -->
    <link rel="stylesheet" href="https://cdn.datatables.net/1.10.19/css/jquery.dataTables.css">

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/typography.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/default-css.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/responsive.css">
</head>

<body>

<!-- Preloader -->
<div id="preloader">
    <div class="loader"></div>
</div>

<div class="page-container">

    <!-- SIDEBAR -->
    <div class="sidebar-menu">
        <div class="sidebar-header">
            <div class="logo">
                <a href="${pageContext.request.contextPath}/admin/dashboard">
                    <img src="${pageContext.request.contextPath}/assets/images/icon/logo.png">
                </a>
            </div>
        </div>

        <div class="main-menu">
            <div class="menu-inner">
                <jsp:include page="../includes/admin-sidebar.jsp"/>
            </div>
        </div>
    </div>

    <!-- MAIN CONTENT -->
    <div class="main-content">

        <!-- HEADER -->
        <div class="header-area">
            <div class="row align-items-center">
                <div class="col-md-6">
                    <div class="nav-btn pull-left">
                        <span></span><span></span><span></span>
                    </div>
                </div>
            </div>
        </div>

        <!-- PAGE TITLE -->
        <div class="page-title-area">
            <div class="row align-items-center">

                <div class="col-sm-6">
                    <div class="breadcrumbs-area clearfix">
                        <h4 class="page-title pull-left">Employee Section</h4>
                    </div>
                </div>

                <div class="col-sm-6 clearfix">
                    <div class="user-profile pull-right">
                        <img class="avatar user-thumb"
                             src="${pageContext.request.contextPath}/assets/images/admin.png">
                        <h4 class="user-name dropdown-toggle" data-toggle="dropdown">
                            ADMIN <i class="fa fa-angle-down"></i>
                        </h4>
                        <div class="dropdown-menu">
                            <a class="dropdown-item"
                               href="${pageContext.request.contextPath}/logout">Log Out</a>
                        </div>
                    </div>
                </div>

            </div>
        </div>

        <div class="main-content-inner">

            <div class="row">
                <div class="col-12 mt-5">

                    <div class="card">
                        <div class="card-body">

                            <div class="data-tables">
                                <center>
                                    <a href="${pageContext.request.contextPath}/admin/add-employee" class="btn btn-info btn-sm">Add New Employee</a>
                                </center>

                                <table id="dataTable3"
                                       class="table table-hover table-striped text-center">

                                    <thead>
                                    <tr>
                                        <th>#</th>
                                        <th>Name</th>
                                        <th>Employee ID</th>
                                        <th>Department</th>
                                        <th>Joined On</th>
                                        <th>Status</th>
                                        <th>Action</th>
                                    </tr>
                                    </thead>

                                    <tbody>

                                    <%
                                        List<Employee> list =
                                                (List<Employee>) request.getAttribute("employees");

                                        int cnt = 1;

                                        if(list != null){
                                            for(Employee e : list){
                                    %>

                                    <tr>
                                        <td><%= cnt++ %></td>

                                        <td>
                                            <%= e.getFirstName() %> <%= e.getLastName() %>
                                        </td>

                                        <td><%= e.getEmpId() %></td>

                                        <td><%= e.getDepartment() %></td>

                                        <td>
                                            <%= new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm")
                                                    .format(e.getRegDate()) %>
                                        </td>

                                        <td>
                                            <% if(e.getStatus()==1){ %>
                                                <span class="badge badge-success">Active</span>
                                            <% } else { %>
                                                <span class="badge badge-danger">Inactive</span>
                                            <% } %>
                                        </td>

                                        <td>

                                            <!-- EDIT -->
                                            <a href="${pageContext.request.contextPath}/admin/update-employee?empid=<%= e.getId() %>">
                                                <i class="fa fa-edit" style="color:green"></i>
                                            </a>

                                            <!-- TOGGLE -->
                                            <% if(e.getStatus()==1){ %>
                                                <a href="${pageContext.request.contextPath}/admin/employees?id=<%= e.getId() %>&type=inactive"
                                                   onclick="return confirm('Inactive employee?')">
                                                    <i class="fa fa-times-circle" style="color:red"></i>
                                                </a>
                                            <% } else { %>
                                                <a href="${pageContext.request.contextPath}/admin/employees?id=<%= e.getId() %>&type=activate"
                                                   onclick="return confirm('Activate employee?')">
                                                    <i class="fa fa-check" style="color:green"></i>
                                                </a>
                                            <% } %>

                                        </td>
                                    </tr>

                                    <%
                                            }
                                        }
                                    %>

                                    </tbody>

                                </table>
                            </div>

                        </div>
                    </div>

                </div>
            </div>

        </div>

        <!-- FOOTER -->
        <jsp:include page="../includes/footer.jsp"/>

    </div>

</div>

<!-- JS -->
<script
		src="${pageContext.request.contextPath}/assets/js/vendor/jquery-2.2.4.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/js/bootstrap.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/js/metisMenu.min.js"></script>

	<script
		src="https://cdn.datatables.net/1.10.19/js/jquery.dataTables.js"></script>

	<script>
		$(document).ready(function() {
			$('#dataTable3').DataTable();
		});
	</script>

	<script src="${pageContext.request.contextPath}/assets/js/plugins.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/scripts.js"></script>


	<!-- jQuery -->
	<script
		src="${pageContext.request.contextPath}/assets/js/vendor/jquery-2.2.4.min.js"></script>

	<!-- Popper (REQUIRED for dropdown) -->
	<script
		src="${pageContext.request.contextPath}/assets/js/popper.min.js"></script>

	<!-- Bootstrap -->
	<script
		src="${pageContext.request.contextPath}/assets/js/bootstrap.min.js"></script>

	<!-- Other -->
	<script
		src="${pageContext.request.contextPath}/assets/js/metisMenu.min.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/plugins.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/scripts.js"></script>

</body>
</html>