<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Notification Management</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css?v=13">
</head>
<body style="background-color: #fafafa;">

<header class="topbar">
    <a href="${pageContext.request.contextPath}/dashboard.jsp" class="topbar-brand">DormApp</a>

    <ul class="topbar-nav">
        <li><a href="${pageContext.request.contextPath}/dashboard.jsp" class="topbar-link">Dashboard</a></li>
        <li><a href="${pageContext.request.contextPath}/studentListView" class="topbar-link">Students</a></li>
        <li><a href="${pageContext.request.contextPath}/roomView" class="topbar-link">My Room</a></li>
        <li><a href="${pageContext.request.contextPath}/studentBillView" class="topbar-link">My Bill</a></li>
    </ul>

    <div class="topbar-right">
        <c:if test="${sessionScope.account.role == 'OWNER'}">
            <div class="d-flex gap-2 me-3">
                <a href="${pageContext.request.contextPath}/studentBillCreate" class="btn-cta" style="padding: 6px 12px; font-size: 13px;"><i class="fas fa-file-invoice-dollar text-primary"></i> Create Bill</a>
                <a href="${pageContext.request.contextPath}/notificationCreate" class="btn-cta" style="padding: 6px 12px; font-size: 13px;"><i class="fas fa-bell text-warning"></i> Add Noti</a>
                <a href="${pageContext.request.contextPath}/contractCreate" class="btn-cta" style="padding: 6px 12px; font-size: 13px;"><i class="fas fa-file-signature text-success"></i> Contract</a>
            </div>
        </c:if>

        <div class="msg-wrapper">
            <div class="icon-badge-container">
                <i class="fas fa-comment-dots msg-icon"></i>

                <c:set var="notiCount" value="${fn:length(notifications)}" />
                <c:if test="${notiCount > 0}">
                    <span class="msg-badge">${notiCount > 99 ? '99+' : notiCount}</span>
                </c:if>
            </div>
            <div class="msg-menu">
                <div class="msg-title">Your Messages
                    <c:if test="${not empty notifications}">
                        <span class="new-tag">${fn:length(notifications)} new</span>
                    </c:if>
                </div>
                <c:choose>
                    <c:when test="${not empty notifications}">
                        <c:forEach var="notify" items="${notifications}" end="2" varStatus="loop">
                            <div class="msg-item">${loop.count}. <c:out value="${notify.title}"/></div>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <div class="msg-item text-center text-muted" style="border: none;">No new messages</div>
                    </c:otherwise>
                </c:choose>
                <a href="${pageContext.request.contextPath}/notificationListView" class="btn-view-all">View All Messages</a>
            </div>
        </div>

        <div class="avatar-wrapper" id="avatarDropdown">
            <c:choose>
                <c:when test="${not empty sessionScope.account.avatar}">
                    <img src="${sessionScope.account.avatar}" alt="Avatar" class="user-avatar">
                </c:when>
                <c:otherwise>
                    <img src="https://ui-avatars.com/api/?name=${sessionScope.account.username}&background=8b5cf6&color=fff" alt="Avatar" class="user-avatar">
                </c:otherwise>
            </c:choose>
            <div class="avatar-menu">
                <div class="avatar-profile">
                    <div class="name">${sessionScope.account.username}</div>
                </div>
                <a href="${pageContext.request.contextPath}/userAccountView">My Profile</a>
                <a href="#">Contact the landlord</a>
                <hr>
                <a href="${pageContext.request.contextPath}/LogoutServlet" class="sign-out-link">Sign Out</a>
            </div>
        </div>
    </div>
</header>

<main class="main-container" style="max-width: 800px;">

    <div class="d-flex justify-content-between align-items-center mb-4 header-controls">
        <h4 class="fw-semibold mb-0" style="color: #111;">📢 Notifications</h4>
        <c:if test="${sessionScope.account.role == 'OWNER'}">
            <a href="${pageContext.request.contextPath}/notificationCreate" class="btn btn-primary" style="background-color: #8b5cf6; border: none; font-weight: 500; border-radius: 8px;">
                <i class="fas fa-plus me-2"></i> Create Notification
            </a>
        </c:if>
    </div>

    <c:if test="${param.error == 'notfound'}">
        <div class="alert alert-danger shadow-sm border-0 mb-4">
            <i class="fas fa-exclamation-triangle me-2"></i> No notification found to delete!
        </div>
    </c:if>
    <c:if test="${param.error == 'constraint'}">
        <div class="alert alert-danger shadow-sm border-0 mb-4">
            <i class="fas fa-exclamation-triangle me-2"></i> Clear the system error!
        </div>
    </c:if>

    <div class="card p-4 border-0 shadow-sm" style="border-radius: 12px;">
        <c:choose>
            <c:when test="${empty pagedNotifications}">
                <div class="text-center py-5">
                    <i class="fas fa-bell-slash fa-3x text-muted mb-3"></i>
                    <h5 class="text-secondary">All caught up!</h5>
                    <p class="text-muted mb-0">No announcements have been made yet.</p>
                </div>
            </c:when>

            <c:otherwise>
                <div class="table-responsive">
                    <table class="table table-hover align-middle">
                        <thead class="table-light">
                        <tr>
                            <th width="5%">ID</th>
                            <th width="25%">Title</th>
                            <th width="45%">Content</th>
                            <th width="15%">Time</th>
                            <c:if test="${sessionScope.account.role == 'OWNER'}">
                                <th width="10%" class="text-center">Action</th>
                            </c:if>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${pagedNotifications}" var="noti">
                            <tr>
                                <td><strong>#${noti.notification_id}</strong></td>
                                <td class="fw-bold" style="color: #444;">${noti.title}</td>
                                <td>
                                    <div style="max-width: 350px; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; cursor: pointer;"
                                         title="Click to view full content"
                                         onclick="this.style.whiteSpace = this.style.whiteSpace === 'nowrap' ? 'normal' : 'nowrap';">
                                            ${noti.content}
                                    </div>
                                </td>
                                <td style="font-size: 13px; color: #777;">
                                    <fmt:formatDate value="${noti.created_at}" pattern="dd/MM/yyyy - HH:mm" />
                                </td>
                                <c:if test="${sessionScope.account.role == 'OWNER'}">
                                    <td class="text-center">
                                        <a href="${pageContext.request.contextPath}/notificationRemove?notificationId=${noti.notification_id}"
                                           class="btn btn-sm btn-light border text-danger"
                                           onclick="return confirm('Delete this notification?');">
                                            <i class="fas fa-trash-alt"></i>
                                        </a>
                                    </td>
                                </c:if>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
                <c:if test="${totalPages > 1}">
                    <nav aria-label="Page navigation" class="mt-4">
                        <ul class="pagination justify-content-end mb-0">
                            <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                                <a class="page-link" href="?page=${currentPage - 1}">Previous</a>
                            </li>

                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <li class="page-item ${currentPage == i ? 'active' : ''}">
                                    <a class="page-link" href="?page=${i}">${i}</a>
                                </li>
                            </c:forEach>

                            <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                                <a class="page-link" href="?page=${currentPage + 1}">Next</a>
                            </li>
                        </ul>
                    </nav>
                </c:if>
            </c:otherwise>
        </c:choose>
    </div>

</main>

<script src="${pageContext.request.contextPath}/js/main.js?v=999"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>