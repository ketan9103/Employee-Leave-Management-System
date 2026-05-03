<div class="user-profile pull-right">
    <img class="avatar user-thumb"
         src="${pageContext.request.contextPath}/assets/images/avatar.jpg"
         alt="avatar">

    <h4 class="user-name dropdown-toggle" data-toggle="dropdown">
        <jsp:include page="logged.jsp" />
        <i class="fa fa-angle-down"></i>
    </h4>

    <div class="dropdown-menu">
        <a class="dropdown-item"
           href="${pageContext.request.contextPath}/myProfile">
            View Profile
        </a>

        <a class="dropdown-item"
           href="${pageContext.request.contextPath}/changePassword">
            Password
        </a>

        <a class="dropdown-item"
           href="${pageContext.request.contextPath}/logout">
            Log Out
        </a>
    </div>
</div>