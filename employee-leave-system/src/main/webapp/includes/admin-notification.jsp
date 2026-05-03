<%@ page import="java.util.*"%>
<%@ page import="com.lms.dao.AdminDAO"%>
<%@ page import="com.lms.model.Leave"%>

<%
AdminDAO dao = new AdminDAO();

int unreadCount = dao.getUnreadCount();
List<Leave> list = dao.getUnreadNotifications();
%>

<li class="dropdown"><i class="ti-bell dropdown-toggle"
	data-toggle="dropdown"> <span><%= unreadCount %></span>
</i>

	<div class="dropdown-menu bell-notify-box notify-box">

		<span class="notify-title"> You have <%= unreadCount %> <b>unread</b>
			notifications!
		</span>

		<div class="notify-list">

			<%
if(list != null){
for(Leave l : list){
%>

			<a
				href="${pageContext.request.contextPath}/admin/leave-details?leaveid=<%= l.getId() %>"
				class="notify-item">

				<div class="notify-thumb">
					<i class="ti-comments-smiley btn-info"></i>
				</div>

				<div class="notify-text">
					<p>
						<b> <%= l.getFirstName() %> <%= l.getLastName() %><br /> (<%= l.getEmpId() %>)
						</b> has recently applied for a leave.
					</p>

					<span>at <%= l.getPostingDate() %></span>
				</div>

			</a>

			<% } } %>

		</div>

	</div></li>