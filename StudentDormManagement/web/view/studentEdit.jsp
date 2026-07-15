<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Student</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css?v=6">
</head>
<body style="background-color: #fafafa;">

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

<main class="main-container" style="max-width: 900px;">

    <div class="mb-4 d-flex align-items-center">
        <a href="${pageContext.request.contextPath}/studentListView" class="btn btn-light border rounded-circle me-3"
           style="width: 40px; height: 40px; display: flex; align-items: center; justify-content: center;">
            <i class="fas fa-arrow-left"></i>
        </a>
        <h4 class="fw-semibold mb-0" style="color: #111;">Edit Student Profile</h4>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger shadow-sm border-0 mb-4" role="alert">
            <i class="fas fa-exclamation-triangle me-2"></i> <c:out value="${errorMessage}"/>
        </div>
    </c:if>

    <div class="card p-5 border-0 shadow-sm" style="border-radius: 15px;">
        <form action="${pageContext.request.contextPath}/studentEdit" method="POST" id="editForm">
            <input type="hidden" name="txtUserId" value="<c:out value='${student.user_id != null ? student.user_id : param.txtUserId}'/>">

            <div class="row g-4">
                <div class="col-md-6">
                    <label for="fullName" class="form-label">Full Name</label>
                    <input type="text" class="form-control" id="fullName" name="txtFullName"
                           value="<c:out value='${param.txtFullName != null ? param.txtFullName : student.full_name}'/>"
                           required>
                </div>

                <div class="col-md-6">
                    <label class="form-label d-block">Gender</label>
                    <c:set var="checkGender" value="${param.txtGender != null ? param.txtGender : student.gender}"/>
                    <div class="d-flex gap-4 mt-2">
                        <div class="form-check">
                            <input class="form-check-input" type="radio" id="male" name="txtGender" value="Nam" ${checkGender == 'Nam' ? 'checked' : ''}>
                            <label class="form-check-label" for="male">Male</label>
                        </div>
                        <div class="form-check">
                            <input class="form-check-input" type="radio" id="female" name="txtGender" value="Nữ" ${(checkGender == 'Nu' || checkGender == 'Nữ') ? 'checked' : ''}>
                            <label class="form-check-label" for="female">Female</label>
                        </div>
                    </div>
                </div>

                <div class="col-md-6">
                    <label for="dob" class="form-label">Date of Birth</label>
                    <input type="date" class="form-control" id="dob" name="txtDob"
                           value="<c:out value='${param.txtDob != null ? param.txtDob : student.dob}'/>" required>
                </div>

                <div class="col-md-6">
                    <label for="cccd" class="form-label">CCCD</label>
                    <input type="text" class="form-control" id="cccd" name="txtCccd"
                           value="<c:out value='${param.txtCccd != null ? param.txtCccd : student.cccd}'/>" required
                           placeholder="12 digits" maxlength="12">
                    <div id="cccdError" class="inline-error">CCCD must contain exactly 12 digits!</div>
                </div>

                <div class="col-md-6">
                    <label for="phone" class="form-label">Phone Number</label>
                    <input type="text" class="form-control" id="phone" name="txtPhone"
                           value="<c:out value='${param.txtPhone != null ? param.txtPhone : student.phone}'/>" required
                           placeholder="10 digits" maxlength="10">
                    <div id="phoneError" class="inline-error">Phone number must contain exactly 10 digits!</div>
                </div>

                <div class="col-md-6">
                    <label for="email" class="form-label">Email</label>
                    <input type="email" class="form-control" id="email" name="txtEmail"
                           value="<c:out value='${param.txtEmail != null ? param.txtEmail : student.email}'/>" required>
                </div>

                <div class="col-md-6">
                    <label for="school" class="form-label">School</label>
                    <input type="text" class="form-control" id="school" name="txtSchool"
                           value="<c:out value='${param.txtSchool != null ? param.txtSchool : student.school}'/>"
                           required>
                </div>

                <div class="col-md-6">
                    <label for="avatar" class="form-label">Avatar URL</label>
                    <input type="text" class="form-control" id="avatar" name="txtAvatar"
                           value="<c:out value='${param.txtAvatar != null ? param.txtAvatar : student.avatar}'/>"
                           required>
                </div>

                <div class="col-12 mt-3">
                    <div class="form-check form-switch p-0 d-flex align-items-center justify-content-between p-3 rounded" style="background-color: #fff; border: 1px solid #ddd;">
                        <div>
                            <label class="form-check-label fw-bold mb-1" for="statusSwitch">Account Status</label>
                            <div class="text-muted" style="font-size: 13px;">ACTIVE/INACTIVE: </div>
                        </div>
                        <div>
                            <input class="form-check-input ms-0 fs-3" type="checkbox" id="statusSwitch" name="status" value="ACTIVE"
                            ${(student.status == 'ACTIVE' || param.status == 'ACTIVE') ? 'checked' : ''} style="cursor: pointer;">
                        </div>
                    </div>
                </div>

                <div class="col-12">
                    <label for="address" class="form-label">Address</label>
                    <input type="text" class="form-control" id="address" name="txtAddress"
                           value="<c:out value='${param.txtAddress != null ? param.txtAddress : student.address}'/>"
                           required>
                </div>
            </div>

            <div class="d-flex justify-content-end gap-3 mt-5 pt-3 border-top">
                <a href="${pageContext.request.contextPath}/studentListView" class="btn btn-light px-4"
                   style="border-radius: 8px; font-weight: 500;">Cancel</a>
                <button type="submit" id="btnSubmit" class="btn btn-primary px-4"
                        style="border-radius: 8px; font-weight: 500; background-color: #8b5cf6; border: none;">
                    <i class="fas fa-save me-2"></i> Save Changes
                </button>
            </div>
        </form>
    </div>
</main>

<c:if test="${param.error == 'notfound'}">
    <script>
        alert("ERROR: The requested student does not exist!");
        window.location.href = "${pageContext.request.contextPath}/studentListView";
    </script>
</c:if>
<script src="${pageContext.request.contextPath}/js/main.js?v=999"></script>
</body>
</html>