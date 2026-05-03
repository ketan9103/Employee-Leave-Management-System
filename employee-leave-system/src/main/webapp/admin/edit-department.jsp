<%@ page import="com.lms.model.Department"%>

<%
if (session.getAttribute("adminlogin") == null) {
	response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
	return;
}

Department d = (Department) request.getAttribute("dept");
%>

<!doctype html>
<html class="no-js" lang="en">

<head>
<meta charset="utf-8">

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

	<div id="preloader">
		<div class="loader"></div>
	</div>

	<div class="page-container">

		<!-- SIDEBAR -->
		<div class="sidebar-menu">
			<div class="sidebar-header">
				<div class="logo">
					<a href="${pageContext.request.contextPath}/admin/dashboard"> <img
						src="${pageContext.request.contextPath}/assets/images/icon/logo.png">
					</a>
				</div>
			</div>

			<div class="main-menu">
				<div class="menu-inner">
					<jsp:include page="../includes/admin-sidebar.jsp" />
				</div>
			</div>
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

					<div class="col-md-6 col-sm-4 clearfix">
						<ul class="notification-area pull-right">

							<li id="full-view"><i class="ti-fullscreen"></i></li>
							<li id="full-view-exit"><i class="ti-zoom-out"></i></li>

							<jsp:include page="../includes/admin-notification.jsp" />

						</ul>
					</div>

				</div>
			</div>

			<!-- PAGE TITLE -->
			<div class="page-title-area">
				<div class="row align-items-center">

					<div class="col-sm-6">
						<div class="breadcrumbs-area clearfix">
							<h4 class="page-title pull-left">Department Section</h4>
							<ul class="breadcrumbs pull-left">
								<li><a
									href="${pageContext.request.contextPath}/admin/departments">Department</a></li>
								<li><span>Update</span></li>
							</ul>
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

			<!-- CONTENT -->
			<div class="main-content-inner">

				<div class="row">
					<div class="col-12 mt-5">

						<div class="card">
							<div class="card-body">

								<%
								String msg = (String) request.getAttribute("msg");
								String error = (String) request.getAttribute("error");

								if (error != null) {
								%>
								<div class="alert alert-danger"><%=error%></div>
								<%
								} else if (msg != null) {
								%>
								<div class="alert alert-success"><%=msg%></div>
								<%
								}
								%>

								<form method="post">

									<input type="hidden" name="deptid" value="<%=d.getId()%>">

									<p class="text-muted font-14 mb-4">Please make changes on
										the form below in order to update department</p>

									<div class="form-group">
										<label>Department Name</label> <input class="form-control"
											name="departmentname" value="<%=d.getDepartmentName()%>"
											required>
									</div>

									<div class="form-group">
										<label>Short Name</label> <input class="form-control"
											name="departmentshortname" value="<%=d.getShortName()%>"
											required>
									</div>

									<div class="form-group">
										<label>Code</label> <input class="form-control"
											name="deptcode" value="<%=d.getCode()%>" required>
									</div>

									<button class="btn btn-primary">MAKE CHANGES</button>

								</form>

							</div>
						</div>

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
		src="${pageContext.request.contextPath}/assets/js/popper.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/js/bootstrap.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/js/metisMenu.min.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/plugins.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/scripts.js"></script>

</body>
</html>