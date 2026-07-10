<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Monthly Bill</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css?v=12">
</head>
<body style="background-color: #fafafa;">

<header class="topbar">
    <a href="${pageContext.request.contextPath}/dashboard.jsp" class="topbar-brand">DormApp</a>

    <ul class="topbar-nav">
        <li><a href="${pageContext.request.contextPath}/dashboard.jsp" class="topbar-link">Dashboard</a></li>
        <li><a href="${pageContext.request.contextPath}/studentListView" class="topbar-link">Students</a></li>
        <li><a href="${pageContext.request.contextPath}/roomView" class="topbar-link">My Room</a></li>
        <li><a href="${pageContext.request.contextPath}/studentBillView" class="topbar-link active">My Bill</a></li>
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

<main class="main-container" style="max-width: 800px;">

    <div class="mb-4 d-flex align-items-center">
        <a href="${pageContext.request.contextPath}/studentBillView" class="btn btn-light border rounded-circle me-3" style="width: 40px; height: 40px; display: flex; align-items: center; justify-content: center;">
            <i class="fas fa-arrow-left"></i>
        </a>
        <h4 class="fw-semibold mb-0" style="color: #111;">Create Monthly Bill</h4>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger shadow-sm border-0 mb-4">
            <i class="fas fa-exclamation-triangle me-2"></i> <c:out value="${errorMessage}"/>
        </div>
    </c:if>
    <c:if test="${isExist}">
        <div class="alert alert-warning shadow-sm border-0 mb-4 fw-bold">
            <i class="fas fa-info-circle me-2"></i> This bill already exists for ${month}/${year}!
        </div>
    </c:if>

    <div class="card p-5 border-0 shadow-sm" style="border-radius: 15px;">
        <form action="${pageContext.request.contextPath}/studentBillCreate" method="POST" id="createBillForm">
            <input type="hidden" id="baseUrl" value="${pageContext.request.contextPath}/studentBillCreate">

            <div class="row g-4">
                <div class="col-md-6">
                    <label class="form-label" style="font-weight: 600;">Select Room</label>
                    <select class="form-select" id="roomSelect" name="txtRoomId" required>
                        <option value="0" disabled ${roomId == null || roomId == 0 ? 'selected' : ''}>-- Select a room --</option>
                        <c:forEach var="room" items="${roomList}">
                            <option value="${room.roomId}" ${roomId == room.roomId ? 'selected' : ''}>Room ${room.roomCode}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="col-md-6">
                    <label class="form-label" style="font-weight: 600;">Period (Month / Year)</label>
                    <div class="d-flex align-items-center gap-2">
                        <input type="number" id="monthInput" name="txtMonth" class="form-control text-center" value="${month}" required min="1" max="12">
                        <span class="fw-bold">/</span>
                        <input type="number" id="yearInput" name="txtYear" class="form-control text-center" value="${year}" required min="2020">
                    </div>
                </div>

                <div class="col-md-6">
                    <label class="form-label" style="font-weight: 600;">Old Electricity Index</label>
                    <input type="number" name="numElectricOld" class="form-control bg-light" value="${utility != null ? utility.electricOld : ''}" readonly style="cursor: not-allowed;" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label" style="font-weight: 600;">New Electricity Index <span style="font-size: 12px; color: gray; font-weight: normal;">(3,500 VND/kWh)</span></label>
                    <input type="number" name="numElectricNew" class="form-control ${isExist ? 'bg-light' : ''}" value="${utility != null ? utility.electricNew : ''}" min="${utility != null ? utility.electricOld : 0}" ${isExist ? 'readonly style="cursor: not-allowed;"' : ''} required>
                </div>

                <div class="col-md-6">
                    <label class="form-label" style="font-weight: 600;">Old Water Index</label>
                    <input type="number" name="numWaterOld" class="form-control bg-light" value="${utility != null ? utility.waterOld : ''}" readonly style="cursor: not-allowed;" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label" style="font-weight: 600;">New Water Index <span style="font-size: 12px; color: gray; font-weight: normal;">(25,000 VND/m&sup3;)</span></label>
                    <input type="number" name="numWaterNew" class="form-control ${isExist ? 'bg-light' : ''}" value="${utility != null ? utility.waterNew : ''}" min="${utility != null ? utility.waterOld : 0}" ${isExist ? 'readonly style="cursor: not-allowed;"' : ''} required>
                </div>

                <div class="col-md-6">
                    <label class="form-label" style="font-weight: 600;">Internet Fee</label>
                    <input type="number" name="numInternetFee" class="form-control ${isExist ? 'bg-light' : ''}" value="<c:out value='${param.numInternetFee != null ? param.numInternetFee : 0}'/>" min="0" step="1000" ${isExist ? 'readonly style="cursor: not-allowed;"' : ''} required>
                </div>
                <div class="col-md-6">
                    <label class="form-label" style="font-weight: 600;">Service Fee</label>
                    <input type="number" name="numServiceFee" class="form-control ${isExist ? 'bg-light' : ''}" value="<c:out value='${param.numServiceFee != null ? param.numServiceFee : 0}'/>" min="0" step="1000" ${isExist ? 'readonly style="cursor: not-allowed;"' : ''} required>
                </div>
            </div>

            <div class="d-flex justify-content-end gap-3 mt-5 pt-4 border-top">
                <a href="${pageContext.request.contextPath}/studentBillView" class="btn btn-light px-4" style="border-radius: 8px; font-weight: 500;">Cancel</a>
                <c:if test="${!isExist && roomId > 0}">
                    <button type="submit" class="btn btn-primary px-4" style="border-radius: 8px; font-weight: 500; background-color: #8b5cf6; border: none;">
                        <i class="fas fa-plus me-2"></i> Create Bill
                    </button>
                </c:if>
            </div>
        </form>
    </div>
</main>

<script src="${pageContext.request.contextPath}/js/main.js?v=9999"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>