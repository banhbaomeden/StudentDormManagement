<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Student Management List</title>
    <style>
        table { width: 100%; border-collapse: collapse; margin-top: 20px;}
        th, td { border: 1px solid #000000; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        .search-bar { margin-bottom: 20px; }
    </style>
</head>
<body>

<h2>Student List</h2>

<c:if test="${param.error == 'notfound'}">
    <script>
        alert("ERROR: The requested student does not exist!");
        window.location.href = "${pageContext.request.contextPath}/studentListView";
    </script>
</c:if>

<c:if test="${param.error == 'constraint'}">
    <script>
        alert("ACTION DENIED: Cannot delete this student because they have active contracts or pending requests in the system!");
        window.location.href = "${pageContext.request.contextPath}/studentListView";
    </script>
</c:if>

<div class="search-bar">
    <form action="${pageContext.request.contextPath}/studentSearch" method="GET">
        <input type="text" name="txtSearch" aria-label="Search" placeholder="Search by name..." value="<c:out value='${searchValue}'/>"/>
        <button type="submit">Search</button>
        <a href="${pageContext.request.contextPath}/studentListView" style="margin-left: 10px; text-decoration: none;">Clear Search</a>
    </form>
</div>

<c:choose>
    <%-- 💡 Chú ý: Dùng chữ 'students' cho khớp với tên biến Controller trả về --%>
    <c:when test="${empty students}">
        <div style="text-align: center; padding: 50px; background-color: #fff; border: 1px solid #ddd; border-radius: 8px;">
            <h3 style="color: #dc3545; margin: 0;">📭 NO DATA</h3>
            <p style="color: #6c757d;">There are no students in the system matching your search.</p>
        </div>
    </c:when>

    <c:otherwise>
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
            <c:forEach var="student" items="${students}">
                <tr>
                    <td><c:out value="${student.student_id}"/></td>
                    <td><c:out value="${student.full_name}"/></td>
                    <td><c:out value="${student.gender}"/></td>
                    <td><c:out value="${student.dob}"/></td>
                    <td><c:out value="${student.cccd}"/></td>
                    <td><c:out value="${student.school}"/></td>
                    <td><c:out value="${student.phone}"/></td>
                    <td><c:out value="${student.email}"/></td>
                    <td><c:out value="${student.address}"/></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/studentEdit?id=${student.user_id}">Edit</a> |
                        <a href="${pageContext.request.contextPath}/studentRemove?id=${student.user_id}" onclick="return confirm('Are you sure you want to remove this student?');">Remove</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>

</body>
</html>