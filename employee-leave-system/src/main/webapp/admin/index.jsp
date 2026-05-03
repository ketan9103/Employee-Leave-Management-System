<%@ page language="java"%>

<!doctype html>
<html class="no-js" lang="en">

<head>
<meta charset="utf-8">
<title>Admin Panel</title>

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

	<div class="login-area">
		<div class="container">
			<div class="login-box ptb--100">

				<form method="post"
					action="${pageContext.request.contextPath}/admin/login">

					<div class="login-form-head">
						<h4>ADMIN PANEL</h4>
						<p>Employee Leave Management System</p>
					</div>

					<div class="login-form-body">

						<!-- ERROR MESSAGE -->
						<%
						String error = (String) request.getAttribute("error");
						if (error != null) {
						%>
						<div style="color: red; text-align: center;"><%=error%></div>
						<%
						}
						%>

						<div class="form-gp">
							<label>Username</label> <input type="text" name="username"
								required> <i class="ti-user"></i>
						</div>

						<div class="form-gp">
							<label>Password</label> <input type="password" name="password"
								required> <i class="ti-lock"></i>
						</div>

						<div class="submit-btn-area">
							<button type="submit">
								Submit <i class="ti-arrow-right"></i>
							</button>
						</div>

						<div class="form-footer text-center mt-5">
							<p>
								<a href="${pageContext.request.contextPath}/index.jsp"> <i
									class="ti-arrow-left"></i> Go Back
								</a>
							</p>
						</div>

					</div>

				</form>

			</div>
		</div>
	</div>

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