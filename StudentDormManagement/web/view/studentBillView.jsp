<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Billing & Payment History</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css?v=11">
</head>
<body>

<c:if test="${param.error == 'paid'}">
    <script>alert("Error: This bill is already paid. Modification or deletion is strict prohibited!");
    window.location.href = "${pageContext.request.contextPath}/studentBillView";</script>
</c:if>
<c:if test="${param.error == 'notfound'}">
    <script>alert("ERROR: The requested bill does not exist or has been deleted!");
    window.location.href = "${pageContext.request.contextPath}/studentBillView";</script>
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
        <h4 class="fw-semibold mb-0" style="color: #111;">Billing History</h4>
    </div>

    <div class="card p-4">
        <c:choose>
            <c:when test="${empty billList}">
                <div class="text-center py-5">
                    <i class="fas fa-file-invoice-dollar fa-3x text-muted mb-3"></i>
                    <h5 class="text-danger">NO DATA</h5>
                    <p class="text-muted">There are no billing records found.</p>
                </div>
            </c:when>

            <c:otherwise>
                <div class="table-responsive">
                    <table class="table table-hover align-middle">
                        <thead class="table-light">
                        <tr>
                            <th>Date</th>
                            <th>Room</th>
                            <th>Tenant</th>
                            <th>Room Fee</th>
                            <th>Utilities</th>
                            <th>Services</th>
                            <th class="text-primary fw-bold">Total Amount</th>
                            <th>Status</th>
                            <c:if test="${sessionScope.account.role == 'OWNER'}">
                                <th class="text-center">Action</th>
                            </c:if>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="item" items="${billList}">
                            <tr>
                                <td><strong>${item.month}/${item.year}</strong></td>
                                <td><span class="badge bg-secondary">${item.roomCode}</span></td>
                                <td>${item.studentName}</td>
                                <td><fmt:formatNumber value="${item.roomFee}" type="currency" currencySymbol="₫"/></td>

                                <td>
                                    <div style="font-size: 12px; color: #555;">
                                        ⚡ <fmt:formatNumber value="${item.electricFee}" type="currency"
                                                            currencySymbol="₫"/><br>
                                        💧 <fmt:formatNumber value="${item.waterFee}" type="currency"
                                                            currencySymbol="₫"/>
                                    </div>
                                </td>

                                <td><fmt:formatNumber value="${item.internetFee + item.serviceFee}" type="currency"
                                                      currencySymbol="₫"/></td>

                                <td class="text-primary fw-bold"><fmt:formatNumber value="${item.total}" type="currency"
                                                                                   currencySymbol="₫"/></td>

                                <td>
                                    <c:choose>
                                        <c:when test="${item.status == 'PAID'}">
                                            <span class="badge bg-success rounded-pill px-3 py-2"><i
                                                    class="fas fa-check-circle me-1"></i> PAID</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge bg-danger rounded-pill px-3 py-2"><i
                                                    class="fas fa-times-circle me-1"></i> UNPAID</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>

                                <c:if test="${sessionScope.account.role == 'OWNER'}">
                                    <td class="text-center text-nowrap">
                                        <c:choose>
                                            <c:when test="${item.status != 'PAID'}">
                                                <a href="${pageContext.request.contextPath}/studentBillPay?billId=${item.billId}&status=PAID"
                                                   class="btn btn-sm btn-success me-1" title="Mark as Paid"><i
                                                        class="fas fa-check"></i></a>
                                            </c:when>
                                            <c:otherwise>
                                                <a href="${pageContext.request.contextPath}/studentBillPay?billId=${item.billId}&status=UNPAID"
                                                   class="btn btn-sm btn-secondary me-1" title="Undo Payment"><i
                                                        class="fas fa-undo"></i></a>
                                            </c:otherwise>
                                        </c:choose>

                                        <c:if test="${item.status != 'PAID'}">
                                            <a href="${pageContext.request.contextPath}/studentBillEdit?billId=${item.billId}"
                                               class="btn btn-sm btn-light border me-1" title="Edit Bill"><i
                                                    class="fas fa-edit text-warning"></i></a>
                                            <a href="${pageContext.request.contextPath}/studentBillDelete?billId=${item.billId}"
                                               class="btn btn-sm btn-light border"
                                               onclick="return confirm('Remove this bill?');" title="Delete Bill"><i
                                                    class="fas fa-trash-alt text-danger"></i></a>
                                        </c:if>
                                    </td>
                                </c:if>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</main>
<script src="${pageContext.request.contextPath}/js/main.js?v=999"></script>
</body>
</html>