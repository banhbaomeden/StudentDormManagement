<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Create Monthly Bill</title>
    <style>
        table { border-collapse: collapse; margin-top: 15px; }
        td { padding: 8px; }
        .error { color: red; font-weight: bold; }
        .readonly-input { background-color: #e9ecef; cursor: not-allowed; }
    </style>
</head>
<body>

<h2>Create Monthly Bill</h2>

<p class="error"><c:out value="${errorMessage}"/></p>

<c:if test="${isExist}">
    <p style="color: red; font-weight: bold; font-size: 18px;">
        This bill already exists for ${month}/${year}!
    </p>
</c:if>

<form action="${pageContext.request.contextPath}/studentBillCreate" method="POST">
    <table>
        <tr>
            <td><label for="roomId">Room ID:</label></td>
            <td>
                <input type="number" id="roomId" name="txtRoomId"
                       value="<c:out value='${param.txtRoomId != null ? param.txtRoomId : roomId}'/>"
                       class="readonly-input" readonly required/>
            </td>
        </tr>
        <tr>
            <td><label>Month / Year:</label></td>
            <td>
                <input type="number" id="monthInput" name="txtMonth"
                       value="${month}" required style="width: 100px;" min="1" max="12"/>
                /
                <input type="number" id="yearInput" name="txtYear"
                       value="${year}" required style="width: 100px;" min="2020"/>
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
                       value="${utility.electricNew}" min="${utility.electricOld}"
            ${isExist ? 'class="readonly-input" readonly' : ''} required/></td>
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
                       value="${utility.waterNew}" min="${utility.waterOld}"
            ${isExist ? 'class="readonly-input" readonly' : ''} required/></td>
        </tr>

        <tr>
            <td><label for="internetFee">Internet Fee:</label></td>
            <td><input type="number" id="internetFee" name="numInternetFee" min="0" step="1000"
                       value="<c:out value='${param.numInternetFee != null ? param.numInternetFee : 0}'/>"
            ${isExist ? 'class="readonly-input" readonly' : ''} required/></td>
        </tr>
        <tr>
            <td><label for="serviceFee">Service Fee:</label></td>
            <td><input type="number" id="serviceFee" name="numServiceFee" min="0" step="1000"
                       value="<c:out value='${param.numServiceFee != null ? param.numServiceFee : 0}'/>"
            ${isExist ? 'class="readonly-input" readonly' : ''} required/></td>
        </tr>

        <tr>
            <td></td>
            <td>
                <c:if test="${!isExist}">
                    <button type="submit">Create Bill</button>
                </c:if>
                <a href="${pageContext.request.contextPath}/studentBillView">Cancel</a>
            </td>
        </tr>
    </table>
</form>

<c:if test="${param.error == 'notfound'}">
    <script>
        alert("⚠️ ERROR: Room ID does not exist or invalid!");
        window.location.href = "${pageContext.request.contextPath}/studentBillView";
    </script>
</c:if>

<script>
    const monthInput = document.getElementById("monthInput");
    const yearInput = document.getElementById("yearInput");
    const roomId = document.getElementById("roomId").value;

    const currentDate = new Date();
    const currentMonth = currentDate.getMonth() + 1;
    const currentYear = currentDate.getFullYear();

    function validateAndReload() {
        let m = parseInt(monthInput.value);
        let y = parseInt(yearInput.value);

        if (y < 2020) y = 2020;
        if (y > currentYear) y = currentYear;

        if (m < 1) m = 12;
        if (m > 12) m = 1;

        if (y === currentYear && m > currentMonth) {
            m = currentMonth;
        }

        monthInput.value = m;
        yearInput.value = y;

        window.location.href = "${pageContext.request.contextPath}/studentBillCreate?roomId=" + roomId + "&month=" + m + "&year=" + y;
    }

    monthInput.addEventListener("change", validateAndReload);
    yearInput.addEventListener("change", validateAndReload);
</script>

</body>
</html>