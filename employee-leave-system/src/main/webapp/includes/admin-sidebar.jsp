<%
    String CurrentPage = (String) request.getAttribute("page");
    String ctx = request.getContextPath();
%>

<nav>
    <ul class="metismenu" id="menu">

        <!-- Dashboard -->
        <li class="<%= "dashboard".equals(page) ? "active" : "" %>">
            <a href="<%= ctx %>/admin/dashboard">
                <i class="ti-dashboard"></i>
                <span>Dashboard</span>
            </a>
        </li>

        <!-- Employee -->
        <li class="<%= "employee".equals(page) ? "active" : "" %>">
            <a href="<%= ctx %>/admin/employees">
                <i class="ti-id-badge"></i>
                <span>Employee Section</span>
            </a>
        </li>

        <!-- Department -->
        <li class="<%= "department".equals(page) ? "active" : "" %>">
            <a href="<%= ctx %>/admin/departments">
                <i class="fa fa-th-large"></i>
                <span>Department Section</span>
            </a>
        </li>

        <!-- Leave Types -->
        <li class="<%= "leave".equals(page) ? "active" : "" %>">
            <a href="<%= ctx %>/admin/leave-types">
                <i class="fa fa-sign-out"></i>
                <span>Leave Types</span>
            </a>
        </li>

        <!-- Manage Leave -->
        <li class="<%= "manage-leave".equals(CurrentPage) ? "active" : "" %>">
            <a href="javascript:void(0)" aria-expanded="true">
                <i class="ti-briefcase"></i>
                <span>Manage Leave</span>
            </a>

            <ul class="collapse">
                <li><a href="<%= ctx %>/admin/pending">Pending</a></li>
                <li><a href="<%= ctx %>/admin/approved">Approved</a></li>
                <li><a href="<%= ctx %>/admin/declined">Declined</a></li>
                <li><a href="<%= ctx %>/admin/leave-history">Leave History</a></li>
            </ul>
        </li>

        <!-- Manage Admin -->
        <li class="<%= "manage-admin".equals(CurrentPage) ? "active" : "" %>">
            <a href="<%= ctx %>/admin/manage-admin">
                <i class="fa fa-lock"></i>
                <span>Manage Admin</span>
            </a>
        </li>

    </ul>
</nav>