<%@ page import="com.lms.model.Leave"%>

<%
if (session.getAttribute("adminlogin") == null) {
	response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
	return;
}

Leave l = (Leave) request.getAttribute("leave");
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

		<!-- MAIN -->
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

			<!-- TITLE -->
			<div class="page-title-area">
				<div class="row align-items-center">

					<div class="col-sm-6">
						<div class="breadcrumbs-area clearfix">
							<h4 class="page-title pull-left">Leave Details</h4>
							<ul class="breadcrumbs pull-left">
								<li><a
									href="${pageContext.request.contextPath}/admin/dashboard">Home</a></li>
								<li><span>Leave Details</span></li>
							</ul>
						</div>
					</div>

				</div>
			</div>

			<div class="main-content-inner">

				<div class="row">
					<div class="col-12 mt-5">

						<div class="card">
							<div class="card-body">

								<h4 class="header-title">Leave Information</h4>

								<table class="table table-bordered">

									<tr>
										<td><b>Employee Name</b></td>
										<td><%=l.getFirstName() + " " + l.getLastName()%></td>

										<td><b>Employee ID</b></td>
										<td><%=l.getEmpId()%></td>
									</tr>

									<tr>
										<td><b>Leave Type</b></td>
										<td><%=l.getLeaveType()%></td>

										<td><b>Status</b></td>
										<td>
											<%
											if (l.getStatus() == 1) {
											%> <span style="color: green">Approved</span>
											<%
											} else if (l.getStatus() == 2) {
											%> <span style="color: red">Declined</span>
											<%
											} else {
											%> <span style="color: blue">Pending</span> <%
 }
 %>
										</td>
									</tr>

									<tr>
										<td><b>From Date</b></td>
										<td><%=l.getFromDate()%></td>

										<td><b>To Date</b></td>
										<td><%=l.getToDate()%></td>
									</tr>

									<tr>
										<td><b>Applied On</b></td>
										<td colspan="3"><%=l.getPostingDate()%></td>
									</tr>

									<tr>
										<td><b>Description</b></td>
										<td colspan="3"><%=l.getDescription()%></td>
									</tr>

									<tr>
										<td><b>Admin Remark</b></td>
										<td colspan="3"><%=l.getAdminRemark() == null ? "Waiting for approval" : l.getAdminRemark()%>
										</td>
									</tr>

								</table>

								<!-- ACTION FORM -->
								<%
								if (l.getStatus() == 0) {
								%>

								<form method="post"
									action="${pageContext.request.contextPath}/admin/leave-details">

									<input type="hidden" name="leaveid" value="<%=l.getId()%>">

									<div class="form-group">
										<label>Action</label> <select name="status"
											class="form-control" required>
											<option value="">Choose</option>
											<option value="1">Approve</option>
											<option value="2">Decline</option>
										</select>
									</div>

									<div class="form-group">
										<label>Remark</label>
										<textarea name="description" class="form-control" required></textarea>
									</div>

									<button type="submit" class="btn btn-success">Submit</button>

								</form>

								<%
								}
								%>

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