<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Student Management List</title>
    <style>
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            border: 1px solid #000000;
            padding: 8px;
            text-align: left;
        }
        th {
            background-color: #f2f2f2;
        }
    </style>
</head>
<body>

    <h2>Student List</h2>
    <form action="${pageContext.request.contextPath}/studentSearch" method="GET" style="margin-bottom: 15px;">
        <input type="text" name="txtSearch" value="${searchValue}" placeholder="Enter student name to search..." style="padding: 5px; width: 250px;">
        <button type="submit" style="padding: 5px 10px;">Search</button>

        <a href="studentListView" style="margin-left: 10px; text-decoration: none;">Clear Search</a>
    </form>
    <table>
        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Gender</th>
            <th>Date of Birth</th>
            <th>CCCD</th>
            <th>School</th>
            <th>Phone</th>
            <th>Email</th>
            <th>Address</th>
            <th>Func</th>

        </tr>
        <c:forEach var="student" items="${students}" varStatus="status">
            <tr>
                <td>${student.student_id}</td>
                <td>${student.full_name}</td>
                <td>${student.gender}</td>
                <td>${student.dob}</td>
                <td>${student.cccd}</td>
                <td>${student.school}</td>
                <td>${student.phone}</td>
                <td>${student.email}</td>
                <td>${student.address}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/studentEdit?id=${student.user_id}">Edit</a>
                    <a href="${pageContext.request.contextPath}/studentRemove?id=${student.user_id}">Remove</a>
                </td>
            </tr>
        </c:forEach>
    </table>

</body>
</html>