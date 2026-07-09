<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Create New Notification</title>
  <style>
    body { font-family: Arial, sans-serif; background-color: #f4f6f9; padding: 20px; }
    .container { max-width: 600px; margin: auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
    .form-group { margin-bottom: 15px; }
    .form-group label { display: block; font-weight: bold; margin-bottom: 5px; color: #333; }
    .form-control { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
    textarea.form-control { resize: vertical; min-height: 120px; }
    .btn { padding: 10px 15px; text-decoration: none; border-radius: 4px; color: white; border: none; cursor: pointer; display: inline-block; }
    .btn-submit { background-color: #007bff; font-size: 16px; font-weight: bold; width: 100%; margin-top: 10px; }
    .btn-submit:hover { background-color: #0056b3; }
    .btn-home { background-color: #6c757d; font-size: 14px; margin-bottom: 20px;}
    .error-msg { color: #dc3545; font-weight: bold; margin-bottom: 15px; background: #f8d7da; padding: 10px; border-radius: 4px;}
    .header-top { display: flex; justify-content: space-between;}
  </style>
</head>
<body>
<div class="container">
  <div class="header-top">
    <a href="notificationListView" class="btn btn-home">⬅️ Return to List</a>
    <a href="${pageContext.request.contextPath}/dashboard.jsp" class="btn btn-home">🏠 Return Home</a>
  </div>

  <h2 style="text-align: center; color: #333;">📝 Create New Notification</h2>

  <c:if test="${not empty errorMessage}">
    <div class="error-msg">${errorMessage}</div>
  </c:if>

  <form action="notificationCreate" method="post">
    <div class="form-group">
      <label for="title">Announcement Title:</label>
      <input type="text" id="title" name="txtTitle" class="form-control" placeholder="Enter title..." required>
    </div>

    <div class="form-group">
      <label for="content">Detailed content:</label>
      <textarea id="content" name="txtContent" class="form-control" placeholder="Enter the message content..." required></textarea>
    </div>

    <button type="submit" class="btn btn-submit">🚀 Post Notification</button>
  </form>
</div>
</body>
</html>