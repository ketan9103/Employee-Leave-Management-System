<%@ page import="java.util.*,com.lms.model.Leave"%>

<%
if (session.getAttribute("emplogin") == null) {
	response.sendRedirect("../index.jsp");
	return;
}

List<Leave> leaves = (List<Leave>) request.getAttribute("leaves");
int cnt = 1;
%>

<!doctype html>
<html class="no-js" lang="en">

<head>
<meta charset="utf-8">
<title>Employee Leave Management System</title>

<link rel="shortcut icon"
	href="${pageContext.request.contextPath}/assets/images/icon/favicon.ico">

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

<!-- datatable -->
<link rel="stylesheet"
	href="https://cdn.datatables.net/1.10.19/css/jquery.dataTables.css">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/typography.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/default-css.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/styles.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/responsive.css">

<script
	src="${pageContext.request.contextPath}/assets/js/vendor/modernizr-2.8.3.min.js"></script>
</head>

<body>



	<div class="page-container">

		<!-- SIDEBAR -->
		<div class="sidebar-menu">
			<div class="sidebar-header">
				<div class="logo">
					<a href="${pageContext.request.contextPath}/applyLeave"> <img
						src="${pageContext.request.contextPath}/assets/images/icon/logo.png"
						alt="logo">
					</a>
				</div>
			</div>

			<div class="main-menu">
				<nav>
					<ul class="metismenu">

						<li><a href="${pageContext.request.contextPath}/applyLeave">
								<i class="ti-user"></i> Apply Leave
						</a></li>

						<li class="active"><a
							href="${pageContext.request.contextPath}/leaveHistory"> <i
								class="ti-agenda"></i> View My Leave History
						</a></li>

					</ul>
				</nav>
			</div>
		</div>

		<!-- MAIN -->
		<div class="main-content">

			<div class="page-title-area">
				<h4>My Leave History</h4>
			</div>

			<div class="main-content-inner">
				<div class="card">
					<div class="card-body">

						<h4 class="header-title">Leave History Table</h4>

						<table id="dataTable" class="table table-hover text-center">

							<thead>
								<tr>
									<th>#</th>
									<th>Type</th>
									<th>Conditions</th>
									<th>From</th>
									<th>To</th>
									<th>Applied</th>
									<th>Admin Remark</th>
									<th>Status</th>
								</tr>
							</thead>

							<tbody>

								<%
								if (leaves == null || leaves.isEmpty()) {
								%>
								<tr>
									<td colspan="8">No leave records found</td>
								</tr>
								<%
								}
								%>

								<%
								if (leaves != null) {
									for (Leave l : leaves) {
								%>

								<tr>
									<td><%=cnt++%></td>
									<td><%=l.getLeaveType()%></td>
									<td><%=l.getDescription()%></td>
									<td><%=l.getFromDate()%></td>
									<td><%=l.getToDate()%></td>
									<td>
										<%
										if (l.getPostingDate() != null) {
											out.print(new java.text.SimpleDateFormat("dd-MM-yyyy").format(l.getPostingDate()));
										} else {
											out.print("N/A");
										}
										%>
									</td>

									<td>
										<%
										if (l.getAdminRemark() == null || l.getAdminRemark().trim().isEmpty()) {
										%> Pending <%
										} else {
										%> <%=l.getAdminRemark()%> at <%=l.getAdminRemarkDate()%> <%
										}
										%>
									</td>

									<td>
										<%
										if (l.getStatus() == 1) {
										%> <span style="color: green">Approved</span> <%
										} else if (l.getStatus() == 2) {
										%> <span style="color: red">Not Approved</span> <%
 } else {
 %> <span style="color: blue">Pending</span> <%
										}
										%>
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

	<script
		src="${pageContext.request.contextPath}/assets/js/vendor/jquery-2.2.4.min.js"></script>

	<script
		src="${pageContext.request.contextPath}/assets/js/popper.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/js/bootstrap.min.js"></script>

	<script
		src="${pageContext.request.contextPath}/assets/js/owl.carousel.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/js/metisMenu.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/js/jquery.slimscroll.min.js"></script>
	<script
		src="${pageContext.request.contextPath}/assets/js/jquery.slicknav.min.js"></script>

	<script src="${pageContext.request.contextPath}/assets/js/plugins.js"></script>
	<script src="${pageContext.request.contextPath}/assets/js/scripts.js"></script>
	<script>
		window.onload = function() {
			var loader = document.getElementById("preloader");
			if (loader) {
				loader.style.display = "none";
			}
		};
	</script>

</body>
</html>