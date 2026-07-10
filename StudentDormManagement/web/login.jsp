<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Login System</title>
    <style>
        table {
            margin-top: 20px;
            border-collapse: collapse;
        }
        td {
            padding: 8px;
        }
        label {
            font-weight: bold;
        }
        input[type="text"], input[type="password"] {
            width: 200px;
            padding: 5px;
        }
        .error {
            color: red;
            font-weight: bold;
        }
    </style>
</head>
<body>

<h2>Login Account</h2>
<div>
<form action="LoginServlet" method="POST">
    <table>
        <tr>
            <td><label>Username:</label></td>
            <td><input type="text" name="txtUsername" value="${param.txtUsername}" required placeholder="Enter username"></td>
        </tr>
        <tr>
            <td><label>Password:</label></td>
            <td><input type="password" name="txtPassword" required placeholder="Enter password"></td>
        </tr>
        <tr>
            <td></td>
            <td>
                <button type="submit">Login</button>
            </td>
        </tr>
    </table>
</form>
</div>
<div>${errorMessage}</div>
<c:if test="${not empty loginError}">
    <div class="alert alert-danger text-center fw-bold mt-3" style="border-radius: 8px;">
        <i class="fas fa-exclamation-circle me-1"></i> ${loginError}
    </div>
</c:if>
</body>
</html>