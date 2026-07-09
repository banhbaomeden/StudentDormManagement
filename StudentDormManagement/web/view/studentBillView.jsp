<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<html>
<head>
    <title>Billing & Payment History</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f7f6; padding: 20px; }
        .bill-card {
            background-color: white;
            border: 1px solid #ddd;
            border-radius: 8px;
            padding: 15px;
            margin-bottom: 20px;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            max-width: 600px;
        }
        .bill-header {
            font-size: 18px;
            font-weight: bold;
            border-bottom: 2px solid #eee;
            padding-bottom: 10px;
            margin-bottom: 10px;
            display: flex;
            justify-content: space-between;
        }
        .status-paid { color: #28a745; }
        .status-unpaid { color: #dc3545; }

        .bill-details p { margin: 5px 0; }
        .total-amount { font-size: 18px; font-weight: bold; color: #007bff; margin-top: 10px; }

        .btn-pay {
            display: inline-block;
            background-color: #007bff;
            color: white;
            padding: 8px 15px;
            text-decoration: none;
            border-radius: 5px;
            margin-top: 15px;
            font-weight: bold;
        }
        .btn-pay:hover { background-color: #0056b3; }
    </style>
</head>
<body>

<h2>Billing & Payment History</h2>

<c:forEach var="item" items="${billList}">
    <div class="bill-card">

        <div class="bill-header">
            <span>Bill Date: ${item.month}/${item.year}</span>

            <c:choose>
                <c:when test="${item.status == 'PAID'}">
                    <span class="status-paid">Payment Status: PAID</span>
                </c:when>
                <c:otherwise>
                    <span class="status-unpaid">Payment Status: UNPAID</span>
                </c:otherwise>
            </c:choose>
        </div>

        <div class="bill-details">
            <p><b>Room Code:</b> ${item.roomCode}</p>
            <p><b>Tenant:</b> ${item.studentName}</p>
            <p><b>Room Fee:</b> <fmt:formatNumber value="${item.roomFee}" type="currency" currencySymbol="VND"/></p>
            <p><b>Electric Fee:</b> <fmt:formatNumber value="${item.electricFee}" type="currency" currencySymbol="VND"/></p>
            <p><b>Water Fee:</b> <fmt:formatNumber value="${item.waterFee}" type="currency" currencySymbol="VND"/></p>
            <p><b>Internet & Services:</b> <fmt:formatNumber value="${item.internetFee + item.serviceFee}" type="currency" currencySymbol="VND"/></p>

            <div class="total-amount">
                Total Amount: <fmt:formatNumber value="${item.total}" type="currency" currencySymbol="VND"/>
            </div>
        </div>
        <c:if test="${sessionScope.account.role == 'OWNER'}">
        <div style="margin-top: 15px;">
            <c:choose>
                <c:when test="${item.status != 'PAID'}">
                    <a href="${pageContext.request.contextPath}/studentBillPay?billId=${item.billId}&status=PAID" class="btn-pay">Mark as Paid</a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/studentBillPay?billId=${item.billId}&status=UNPAID" class="btn-pay" style="background-color: #6c757d;">Undo</a>
                </c:otherwise>
            </c:choose>

            <c:if test="${item.status != 'PAID'}">
                <a href="${pageContext.request.contextPath}/studentBillEdit?billId=${item.billId}"
                   class="btn-pay" style="background-color: #ffc107; color: black; margin-left: 10px;">
                    Edit
                </a>

                <a href="${pageContext.request.contextPath}/studentBillDelete?billId=${item.billId}"
                   class="btn-pay" style="background-color: #dc3545; margin-left: 10px;"
                   onclick="return confirm('Are you sure you want to delete this bill?');">
                    Delete
                </a>
            </c:if>
        </div>
        </c:if>
    </div>
</c:forEach>

<c:if test="${empty billList}">
    <p style="color: red;">No billing records found.</p>
</c:if>

<c:if test="${param.error == 'paid'}">
    <script>
        alert("Error: This bill is already paid. Modification or deletion is strictly prohibited!");
        window.location.href = "${pageContext.request.contextPath}/studentBillView";
    </script>
</c:if>

<c:if test="${param.error == 'notfound'}">
    <script>
        alert("ERROR: The requested bill does not exist or has been deleted!");
        window.location.href = "${pageContext.request.contextPath}/studentBillView";
    </script>
</c:if>
</body>
</html>