<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Create New Notification</title>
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
        <c:if test="${not empty notifications}">
          <span class="msg-badge">${fn:length(notifications)}</span>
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

<main class="main-container" style="max-width: 700px;">

  <div class="mb-4 d-flex align-items-center">
    <a href="${pageContext.request.contextPath}/notificationListView" class="btn btn-light border rounded-circle me-3" style="width: 40px; height: 40px; display: flex; align-items: center; justify-content: center;" title="Return to List">
      <i class="fas fa-arrow-left"></i>
    </a>
    <h4 class="fw-semibold mb-0" style="color: #111;">📝 Create New Notification</h4>
  </div>

  <c:if test="${not empty errorMessage}">
    <div class="alert alert-danger shadow-sm border-0 mb-4">
      <i class="fas fa-exclamation-triangle me-2"></i> <c:out value="${errorMessage}"/>
    </div>
  </c:if>

  <div class="card p-5 border-0 shadow-sm" style="border-radius: 15px;">
    <form action="${pageContext.request.contextPath}/notificationCreate" method="post">

      <div class="mb-4">
        <label for="title" class="form-label" style="font-weight: 600; color: #444;">Announcement Title</label>
        <input type="text" id="title" name="txtTitle" class="form-control form-control-lg" placeholder="Enter title..." required style="border-radius: 8px; font-size: 15px;">
      </div>

      <div class="mb-4">
        <label for="content" class="form-label" style="font-weight: 600; color: #444;">Detailed Content</label>
        <textarea id="content" name="txtContent" class="form-control" rows="6" placeholder="Enter the message content here..." required style="border-radius: 8px; resize: vertical;"></textarea>
      </div>

      <div class="d-flex justify-content-end gap-3 mt-4 pt-4 border-top">
        <a href="${pageContext.request.contextPath}/notificationListView" class="btn btn-light px-4" style="border-radius: 8px; font-weight: 500;">Cancel</a>
        <button type="submit" class="btn btn-primary px-4" style="border-radius: 8px; font-weight: 500; background-color: #28a745; border: none;">
          <i class="fas fa-paper-plane me-2"></i> Post Notification
        </button>
      </div>
    </form>
  </div>
</main>

<script src="${pageContext.request.contextPath}/js/main.js?v=999"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>