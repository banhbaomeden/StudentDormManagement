<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Notification List</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; padding: 20px; }
        .container { max-width: 800px; margin: auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        .btn { padding: 8px 15px; text-decoration: none; border-radius: 4px; color: white; border: none; cursor: pointer; }
        .btn-home { background-color: #6c757d; }
        .btn-add { background-color: #28a745; }
        .btn-delete { background-color: #dc3545; font-size: 13px; padding: 5px 10px; }
        .noti-item { border-left: 4px solid #007bff; padding: 15px; margin-bottom: 15px; background: #f8f9fa; display: flex; justify-content: space-between; align-items: flex-start;}
        .noti-content h4 { margin: 0 0 5px 0; color: #333; }
        .noti-time { font-size: 12px; color: #777; margin-bottom: 8px; }
        .noti-text { color: #555; margin: 0; }
        .alert { padding: 10px; color: white; background-color: #dc3545; margin-bottom: 15px; border-radius: 4px; }
    </style>
</head>
<body>
<div class="container">
    <div class="header">
        <h2>📢 Notification Management</h2>
        <div>
            <a href="../dashboard.jsp" class="btn btn-home">🏠 Return Home</a>
            <c:if test="${sessionScope.account.role == 'OWNER'}">
            <a href="notificationCreate" class="btn btn-add">➕ Create a new notification</a>
            </c:if>
        </div>
    </div>

    <c:if test="${param.error == 'notfound'}">
        <div class="alert">No notification found to delete!</div>
    </c:if>
    <c:if test="${param.error == 'constraint'}">
        <div class="alert">Clear the system error!</div>
    </c:if>

    <c:forEach items="${notifications}" var="noti">
        <div class="noti-item">
            <div class="noti-content">
                <h4>${noti.title}</h4>
                <div class="noti-time">
                     <fmt:formatDate value="${noti.created_at}" pattern="dd/MM/yyyy HH:mm:ss" />
                </div>
                <p class="noti-text">${noti.content}</p>
            </div>
            <c:if test="${sessionScope.account.role == 'OWNER'}">
            <a href="notificationRemove?notificationId=${noti.notification_id}"
               class="btn btn-delete"
               onclick="return confirm('Are you sure you want to delete this notification?');">🗑️ Delete</a>
            </c:if>
        </div>
    </c:forEach>

    <c:if test="${empty notifications}">
        <p style="text-align: center; color: #777;">No announcements have been made yet.</p>
    </c:if>
</div>
</body>
</html>