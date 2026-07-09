<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Edit Monthly Bill</title>
    <style>
        table { border-collapse: collapse; margin-top: 15px; }
        td { padding: 8px; }
        .error { color: red; font-weight: bold; }
        .readonly-input { background-color: #e9ecef; cursor: not-allowed; }
    </style>
</head>
<body>
<h2>Edit Monthly Bill</h2>

<p class="error"><c:out value="${errorMessage}"/></p>

<form action="${pageContext.request.contextPath}/studentBillEdit" method="POST">

    <input type="hidden" name="billId" value="${bill.billId}">

    <table>
        <tr>
            <td><label for="roomId">Room ID:</label></td>
            <td>
                <input type="number" id="roomId" name="txtRoomId"
                       value="${bill.roomId}"
                       class="readonly-input" readonly required/>
            </td>
        </tr>
        <tr>
            <td><label>Month / Year:</label></td>
            <td>
                <input type="number" id="monthInput" name="txtMonth"
                       value="${bill.month}" class="readonly-input" readonly style="width: 100px;"/>
                /
                <input type="number" id="yearInput" name="txtYear"
                       value="${bill.year}" class="readonly-input" readonly style="width: 100px;"/>
            </td>
        </tr>

        <tr>
            <td><label for="electricOld">Old Electricity Index:</label></td>
            <td><input type="number" id="electricOld" name="numElectricOld"
                       value="${utility.electricOld}" class="readonly-input" readonly required/></td>
        </tr>
        <tr>
            <td>
                <label for="electricNew">New Electricity Index:</label>
                <br><span style="font-size: 12px; color: gray;">(3,500 VND/kWh)</span>
            </td>
            <td><input type="number" id="electricNew" name="numElectricNew"
                       value="${utility.electricNew}" min="${utility.electricOld}" required/></td>
        </tr>

        <tr>
            <td><label for="waterOld">Old Water Index:</label></td>
            <td><input type="number" id="waterOld" name="numWaterOld"
                       value="${utility.waterOld}" class="readonly-input" readonly required/></td>
        </tr>
        <tr>
            <td>
                <label for="waterNew">New Water Index:</label>
                <br><span style="font-size: 12px; color: gray;">(25,000 VND/m&sup3;)</span>
            </td>
            <td><input type="number" id="waterNew" name="numWaterNew"
                       value="${utility.waterNew}" min="${utility.waterOld}" required/></td>
        </tr>

        <tr>
            <td><label for="internetFee">Internet Fee:</label></td>
            <td><input type="number" id="internetFee" name="numInternetFee" min="0" step="1000"
                       value="${bill.internetFee}" required/></td>
        </tr>
        <tr>
            <td><label for="serviceFee">Service Fee:</label></td>
            <td><input type="number" id="serviceFee" name="numServiceFee" min="0" step="1000"
                       value="${bill.serviceFee}" required/></td>
        </tr>

        <tr>
            <td></td>
            <td>
                <button type="submit">Update Bill</button>
                <a href="${pageContext.request.contextPath}/studentBillView">Cancel</a>
            </td>
        </tr>
    </table>
</form>
<c:if test="${param.error == 'notfound'}">
    <script>
        alert("ERROR: The requested bill does not exist or has been deleted!");
        window.location.href = "${pageContext.request.contextPath}/studentBillView";
    </script>
</c:if>
</body>
</html>