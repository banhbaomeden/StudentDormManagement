<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Management</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css?v=6">
</head>
<body>

<c:if test="${param.error == 'notfound'}">
    <script>alert("ERROR: The requested student does not exist!");
    window.location.href = "${pageContext.request.contextPath}/studentListView";</script>
</c:if>
<c:if test="${param.error == 'constraint'}">
    <script>alert("ACTION DENIED: Cannot delete this student!");
    window.location.href = "${pageContext.request.contextPath}/studentListView";</script>
</c:if>

<header class="topbar">
    <a href="${pageContext.request.contextPath}/dashboard.jsp" class="topbar-brand">
        DormApp
    </a>

    <ul class="topbar-nav">
        <li><a href="${pageContext.request.contextPath}/dashboard.jsp" class="topbar-link">Dashboard</a></li>
        <li><a href="${pageContext.request.contextPath}/studentListView" class="topbar-link active">Students</a></li>
        <li><a href="${pageContext.request.contextPath}/roomView" class="topbar-link">My Room</a></li>
        <li><a href="${pageContext.request.contextPath}/studentBillView" class="topbar-link">My Bill</a></li>
    </ul>

    <div class="topbar-right">

        <c:if test="${sessionScope.account.role == 'OWNER'}">
            <div class="d-flex gap-2 me-3">
                <a href="${pageContext.request.contextPath}/studentBillCreate" class="btn-cta"
                   style="padding: 6px 12px; font-size: 13px;"><i class="fas fa-file-invoice-dollar text-primary"></i>
                    Create Bill</a>
                <a href="${pageContext.request.contextPath}/notificationCreate" class="btn-cta"
                   style="padding: 6px 12px; font-size: 13px;"><i class="fas fa-bell text-warning"></i> Add Noti</a>
                <a href="${pageContext.request.contextPath}/contractCreate" class="btn-cta"
                   style="padding: 6px 12px; font-size: 13px;"><i class="fas fa-file-signature text-success"></i>
                    Contract</a>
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

                <a href="${pageContext.request.contextPath}/notificationListView" class="btn-view-all">View All
                    Messages</a>
            </div>
        </div>

        <div class="avatar-wrapper" id="avatarDropdown">
            <c:choose>
                <c:when test="${not empty sessionScope.account.avatar}">
                    <img src="${sessionScope.account.avatar}" alt="Avatar" class="user-avatar">
                </c:when>
                <c:otherwise>
                    <img src="https://ui-avatars.com/api/?name=${sessionScope.account.username}&background=8b5cf6&color=fff"
                         alt="Avatar" class="user-avatar">
                </c:otherwise>
            </c:choose>

            <div class="avatar-menu">
                <div class="avatar-profile">
                    <c:choose>
                        <c:when test="${not empty sessionScope.account.avatar}">
                            <img src="${sessionScope.account.avatar}" alt="Avatar">
                        </c:when>
                        <c:otherwise>
                            <img src="https://ui-avatars.com/api/?name=${sessionScope.account.username}&background=8b5cf6&color=fff"
                                 alt="Avatar">
                        </c:otherwise>
                    </c:choose>
                    <div class="name">${sessionScope.account.username}</div>
                </div>
                <a href="${pageContext.request.contextPath}/userAccountView">My Profile</a>
                <a href="#">Contact the landlord</a>
                <a href="${pageContext.request.contextPath}/LogoutServlet" class="sign-out-link">Sign Out</a>
            </div>
        </div>
    </div>
</header>

<main class="main-container">
    <div class="d-flex justify-content-between align-items-center mb-4 header-controls">
        <h4 class="fw-semibold mb-0" style="color: #111;">Student Management</h4>

        <div class="d-flex align-items-center gap-3">
            <c:if test="${sessionScope.account.role == 'OWNER'}">
                <a href="${pageContext.request.contextPath}/studentAdd" class="btn btn-primary shadow-sm" style="background-color: #8b5cf6; border: none; font-weight: 500; border-radius: 8px; white-space: nowrap;">
                    <i class="fas fa-user-plus me-2"></i> Assign Student Profile
                </a>
            </c:if>

            <form action="${pageContext.request.contextPath}/studentListView" method="GET" class="search-form mb-0">
                <div class="search-box">
                    <input type="text" name="txtSearch" placeholder="Search students..."
                           value="<c:out value='${searchValue}'/>">
                    <button type="submit" class="search-btn"><i class="fas fa-search"></i></button>
                </div>
            </form>
        </div>
    </div>

    <div class="card p-4">
        <c:choose>
            <c:when test="${empty students}">
                <div class="text-center py-5">
                    <i class="fas fa-folder-open fa-3x text-muted mb-3"></i>
                    <h5 class="text-danger">NO DATA</h5>
                    <p class="text-muted">There are no students matching your search.</p>
                </div>
            </c:when>

            <c:otherwise>
                <div class="table-responsive">
                    <table id="studentTable" class="table table-hover align-middle">
                        <thead class="table-light">
                        <c:set var="toggleDir" value="${sortDir == 'ASC' ? 'DESC' : 'ASC'}"/>

                        <tr>
                            <th>
                                <a href="?txtSearch=<c:url value='${searchValue}'/>&page=${currentPage}&sortCol=student_id&sortDir=${sortCol == 'student_id' ? toggleDir : 'ASC'}"
                                   class="text-dark text-decoration-none">
                                    ID <i
                                        class="fas fa-sort${sortCol == 'student_id' ? (sortDir == 'ASC' ? '-up' : '-down') : ''} text-muted ms-1"></i>
                                </a>
                            </th>
                            <th>
                                <a href="?txtSearch=<c:url value='${searchValue}'/>&page=${currentPage}&sortCol=full_name&sortDir=${sortCol == 'full_name' ? toggleDir : 'ASC'}"
                                   class="text-dark text-decoration-none">
                                    Full Name <i
                                        class="fas fa-sort${sortCol == 'full_name' ? (sortDir == 'ASC' ? '-up' : '-down') : ''} text-muted ms-1"></i>
                                </a>
                            </th>
                            <th>
                                <a href="?txtSearch=<c:url value='${searchValue}'/>&page=${currentPage}&sortCol=gender&sortDir=${sortCol == 'gender' ? toggleDir : 'ASC'}"
                                   class="text-dark text-decoration-none">
                                    Gender <i
                                        class="fas fa-sort${sortCol == 'gender' ? (sortDir == 'ASC' ? '-up' : '-down') : ''} text-muted ms-1"></i>
                                </a>
                            </th>
                            <th>D.O.B</th>

                            <c:if test="${sessionScope.account.role == 'OWNER'}">
                                <th>CCCD</th>
                            </c:if>
                            <th>School</th>
                            <c:if test="${sessionScope.account.role == 'OWNER'}">
                                <th>Phone</th>
                                <th>Email</th>
                                <th>Address</th>
                                <th class="text-center">Action</th>
                            </c:if>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="student" items="${students}">
                            <c:set var="isInactive" value="${student.status == 'INACTIVE'}"/>

                            <tr style="${isInactive ? 'opacity: 0.5; background-color: #f1f3f5;' : ''}">
                                <td><strong>#<c:out value="${student.student_id}"/></strong></td>
                                <td>
                                    <c:if test="${isInactive}"><span
                                            class="badge bg-secondary me-1">INACTIVE</span></c:if>
                                    <c:out value="${student.full_name}"/>
                                </td>
                                <td><c:out value="${student.gender}"/></td>
                                <td><c:out value="${student.dob}"/></td>
                                <c:if test="${sessionScope.account.role == 'OWNER'}">
                                    <td><c:out value="${student.cccd}"/></td>
                                </c:if>
                                <td><c:out value="${student.school}"/></td>
                                <c:if test="${sessionScope.account.role == 'OWNER'}">
                                    <td><c:out value="${student.phone}"/></td>
                                    <td><c:out value="${student.email}"/></td>
                                    <td>
                                        <div style="max-width: 150px; white-space: nowrap; overflow: hidden; text-overflow: ellipsis;"
                                             title="<c:out value='${student.address}'/>">
                                            <c:out value="${student.address}"/>
                                        </div>
                                    </td>
                                    <td class="text-center text-nowrap">
                                        <c:choose>
                                            <c:when test="${isInactive}">
                                                <a href="${pageContext.request.contextPath}/studentRestore?id=${student.user_id}"
                                                   class="btn btn-sm btn-success border shadow-sm"
                                                   onclick="return confirm('Restore this student?');">
                                                    <i class="fas fa-undo"></i> Undo
                                                </a>
                                            </c:when>
                                            <c:otherwise>
                                                <a href="${pageContext.request.contextPath}/studentEdit?id=${student.user_id}"
                                                   class="btn btn-sm btn-light border me-1"><i
                                                        class="fas fa-edit text-warning"></i></a>
                                                <a href="${pageContext.request.contextPath}/studentRemove?id=${student.user_id}"
                                                   class="btn btn-sm btn-light border"
                                                   onclick="return confirm('Move this student to INACTIVE status?');"><i
                                                        class="fas fa-trash-alt text-danger"></i></a>
                                            </c:otherwise>
                                        </c:choose>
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
                                <a class="page-link"
                                   href="?txtSearch=<c:url value='${searchValue}'/>&page=${currentPage - 1}&sortCol=${sortCol}&sortDir=${sortDir}">Previous</a>
                            </li>

                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <li class="page-item ${currentPage == i ? 'active' : ''}">
                                    <a class="page-link" href="?txtSearch=<c:url value='${searchValue}'/>&page=${i}&sortCol=${sortCol}&sortDir=${sortDir}">${i}</a>
                                </li>
                            </c:forEach>

                            <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                                <a class="page-link"
                                   href="?txtSearch=<c:url value='${searchValue}'/>&page=${currentPage + 1}&sortCol=${sortCol}&sortDir=${sortDir}">Next</a>
                            </li>
                        </ul>
                    </nav>
                </c:if>

            </c:otherwise>
        </c:choose>
    </div>
</main>
</body>
<script src="${pageContext.request.contextPath}/js/main.js?v=999"></script>
</html>