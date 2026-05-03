<%@ page import="java.util.*"%>

<%
if (session.getAttribute("adminlogin") == null) {
	response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
	return;
}
%>

<!doctype html>
<html class="no-js" lang="en">

<head>
<meta charset="utf-8">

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
<script>
	function valid() {
		var p = document.forms["form"]["password"].value;
		var cp = document.forms["form"]["confirmpassword"].value;

		if (p !== cp) {
			alert("Password and Confirm Password do not match!");
			return false;
		}
		return true;
	}
</script>
</head>

<body>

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

		<!-- MAIN -->
		<div class="main-content">

			<!-- HEADER -->
			<div class="header-area">
				<ul class="notification-area pull-right">
					<jsp:include page="../includes/admin-notification.jsp" />
				</ul>
			</div>

			<!-- TITLE -->
			<div class="page-title-area">
				<h4>Add Admin</h4>
			</div>

			<div class="main-content-inner">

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

						<form name="form" method="post" onsubmit="return valid();">

							<div class="form-group">
								<label>Full Name</label> <input class="form-control"
									name="fullname" required>
							</div>

							<div class="form-group">
								<label>Email</label> <input class="form-control" type="email"
									name="email" required>
							</div>

							<div class="form-group">
								<label>Username</label> <input class="form-control"
									name="username" required>
							</div>

							<div class="form-group">
								<label>Password</label> <input class="form-control"
									type="password" name="password" required>
							</div>

							<div class="form-group">
								<label>Confirm Password</label> <input class="form-control"
									type="password" name="confirmpassword" required>
							</div>

							<button class="btn btn-primary">Add Admin</button>

						</form>

					</div>
				</div>

			</div>

		</div>
	</div>

	<script
		src="${pageContext.request.contextPath}/assets/js/vendor/jquery-2.2.4.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/js/popper.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/js/bootstrap.min.js"></script>

</body>
</html>