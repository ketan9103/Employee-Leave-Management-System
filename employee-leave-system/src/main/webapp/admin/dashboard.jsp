<%@ page import="java.util.*"%>
<%@ page import="com.lms.model.Leave"%>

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
<title>Admin Panel - Dashboard</title>

<!-- CSS -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/bootstrap.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/font-awesome.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/themify-icons.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/metisMenu.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/owl.carousel.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/slicknav.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/typography.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/default-css.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/styles.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/responsive.css">
</head>

<body>

	<!-- PRELOADER -->
	<div id="preloader">
		<div class="loader"></div>
	</div>

	<div class="page-container">

		<!-- SIDEBAR -->
		<div class="sidebar-menu">
			<jsp:include page="../includes/admin-sidebar.jsp" />
		</div>

		<!-- MAIN CONTENT -->
		<div class="main-content">

			<!-- HEADER -->
			<div class="header-area">
				<div class="row align-items-center">
					<div class="col-md-6 col-sm-8 clearfix">
						<div class="nav-btn pull-left">
							<span></span><span></span><span></span>
						</div>
					</div>
					
				</div>
				
				
			</div>

			<!-- TITLE -->
			<div class="page-title-area">
				<div class="row align-items-center">

					<div class="col-sm-6">
						<div class="breadcrumbs-area clearfix">
							<h4 class="page-title pull-left">Admin Dashboard</h4>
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

				<!-- CARDS -->
				<div class="row">

					<div class="col-md-4">
						<div class="single-report mb-xs-30">
							<div class="s-report-inner pr--20 pt--30 mb-3">
								<div class="icon">
									<i class="fa fa-briefcase"></i>
								</div>

								<div class="s-report-title d-flex justify-content-between">
									<h4 class="header-title mb-0">Available Leave Types</h4>
								</div>

								<div class="d-flex justify-content-between pb-2">
									<h1><%= request.getAttribute("leaveTypeCount") %></h1>
									<span>Leave Types</span>
								</div>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						<div class="single-report mb-xs-30">
							<div class="s-report-inner pr--20 pt--30 mb-3">
								<div class="icon">
									<i class="fa fa-users"></i>
								</div>

								<div class="s-report-title d-flex justify-content-between">
									<h4 class="header-title mb-0">Registered Employees</h4>
								</div>

								<div class="d-flex justify-content-between pb-2">
									<h1><%= request.getAttribute("employeeCount") %></h1>
									<span>Active Employees</span>
								</div>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						<div class="single-report">
							<div class="s-report-inner pr--20 pt--30 mb-3">
								<div class="icon">
									<i class="fa fa-th-large"></i>
								</div>

								<div class="s-report-title d-flex justify-content-between">
									<h4 class="header-title mb-0">Available Departments</h4>
								</div>

								<div class="d-flex justify-content-between pb-2">
									<h1><%= request.getAttribute("deptCount") %></h1>
									<span>Employee Departments</span>
								</div>
							</div>
						</div>
					</div>

				</div>

				<br>

				<div class="row">

					<div class="col-md-4">
						<div class="single-report mb-xs-30">
							<div class="s-report-inner pr--20 pt--30 mb-3">
								<div class="icon">
									<i class="fa fa-spinner"></i>
								</div>

								<div class="s-report-title d-flex justify-content-between">
									<h4 class="header-title mb-0">Pending Application</h4>
								</div>

								<div class="d-flex justify-content-between pb-2">
									<h1><%= request.getAttribute("pendingCount") %></h1>
									<span>Pending</span>
								</div>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						<div class="single-report mb-xs-30">
							<div class="s-report-inner pr--20 pt--30 mb-3">
								<div class="icon">
									<i class="fa fa-times"></i>
								</div>

								<div class="s-report-title d-flex justify-content-between">
									<h4 class="header-title mb-0">Declined Application</h4>
								</div>

								<div class="d-flex justify-content-between pb-2">
									<h1><%= request.getAttribute("declinedCount") %></h1>
									<span>Declined</span>
								</div>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						<div class="single-report">
							<div class="s-report-inner pr--20 pt--30 mb-3">
								<div class="icon">
									<i class="fa fa-check-square-o"></i>
								</div>

								<div class="s-report-title d-flex justify-content-between">
									<h4 class="header-title mb-0">Approved Application</h4>
								</div>

								<div class="d-flex justify-content-between pb-2">
									<h1><%= request.getAttribute("approvedCount") %></h1>
									<span>Approved</span>
								</div>
							</div>
						</div>
					</div>

				</div>

				<!-- TABLE -->
				<div class="card mt-4">
					<div class="card-body">
						<h4>Recent Leave Requests</h4>

						<table class="table table-bordered text-center">

							<thead>
								<tr>
									<th>S.N</th>
									<th>Emp ID</th>
									<th>Name</th>
									<th>Leave Type</th>
									<th>Date</th>
									<th>Status</th>
									<th>Action</th>
								</tr>
							</thead>

							<tbody>

								<%
                        List<Leave> list = (List<Leave>) request.getAttribute("recentLeaves");
                        int cnt = 1;

                        if(list != null){
                            for(Leave l : list){
                        %>

								<tr>
									<td><%= cnt++ %></td>
									<td><%= l.getEmpId() %></td>
									<td><%= l.getFirstName() + " " + l.getLastName() %></td>
									<td><%= l.getLeaveType() %></td>
									<td><%= l.getPostingDate() %></td>

									<td>
										<% if(l.getStatus()==1){ %> <span style="color: green">Approved</span>
										<% } else if(l.getStatus()==2){ %> <span style="color: red">Declined</span>
										<% } else { %> <span style="color: blue">Pending</span> <% } %>
									</td>

									<td><a href="#" class="btn btn-secondary btn-sm">View</a>
									</td>
								</tr>

								<% } } %>

							</tbody>

						</table>
					</div>
				</div>

			</div>

			<jsp:include page="../includes/footer.jsp" />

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