<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Edit Student</title>
    <style>
        table { border-collapse: collapse; }
        td { padding: 8px; }
        label { font-weight: bold; }
        input[type="text"], input[type="date"], input[type="email"] {
            width: 250px; padding: 5px;
        }
        .error { color: red; font-weight: bold; }
        /* 💡 Style cho chữ lỗi mọc ra dưới input */
        .inline-error { color: red; font-size: 12px; display: none; margin-top: 3px; }
        .input-error { border: 2px solid red !important; outline: none; }
    </style>
</head>
<body>

<h2>Edit Student</h2>

<p class="error"><c:out value="${errorMessage}"/></p>

<form action="${pageContext.request.contextPath}/studentEdit" method="POST" id="editForm">

    <input type="hidden" name="txtUserId" value="${student.user_id}">

    <table>
        <tr>
            <td><label for="fullName">Full Name:</label></td>
            <td><input type="text" id="fullName" name="txtFullName" value="<c:out value='${param.txtFullName != null ? param.txtFullName : student.full_name}'/>" required></td>
        </tr>
        <tr>
            <td><label>Gender:</label></td>
            <td>
                <c:set var="checkGender" value="${param.txtGender != null ? param.txtGender : student.gender}" />
                <input type="radio" id="male" name="txtGender" value="Nam" ${checkGender == 'Nam' ? 'checked' : ''}><label for="male"> Male</label>
                <input type="radio" id="female" name="txtGender" value="Nu" ${checkGender == 'Nu' ? 'checked' : ''}><label for="female"> Female</label>
            </td>
        </tr>
        <tr>
            <td><label for="dob">Date of Birth:</label></td>
            <td><input type="date" id="dob" name="txtDob" value="<c:out value='${param.txtDob != null ? param.txtDob : student.dob}'/>" required></td>
        </tr>
        <tr>
            <td><label for="cccd">CCCD:</label></td>
            <td>
                <input type="text" id="cccd" name="txtCccd" value="<c:out value='${param.txtCccd != null ? param.txtCccd : student.cccd}'/>" required placeholder="12 digits" maxlength="12">
                <div id="cccdError" class="inline-error">CCCD must contain exactly 12 digits!</div>
            </td>
        </tr>
        <tr>
            <td><label for="school">School:</label></td>
            <td><input type="text" id="school" name="txtSchool" value="<c:out value='${param.txtSchool != null ? param.txtSchool : student.school}'/>" required></td>
        </tr>
        <tr>
            <td><label for="phone">Phone:</label></td>
            <td>
                <input type="text" id="phone" name="txtPhone" value="<c:out value='${param.txtPhone != null ? param.txtPhone : student.phone}'/>" required placeholder="10 digits" maxlength="10">
                <div id="phoneError" class="inline-error">Phone number must contain exactly 10 digits!</div>
            </td>
        </tr>
        <tr>
            <td><label for="email">Email:</label></td>
            <td><input type="email" id="email" name="txtEmail" value="<c:out value='${param.txtEmail != null ? param.txtEmail : student.email}'/>" required></td>
        </tr>
        <tr>
            <td><label for="address">Address:</label></td>
            <td><input type="text" id="address" name="txtAddress" value="<c:out value='${param.txtAddress != null ? param.txtAddress : student.address}'/>" required></td>
        </tr>
        <tr>
            <td><label for="avatar">Avatar:</label></td>
            <td><input type="text" id="avatar" name="txtAvatar" value="<c:out value='${param.txtAvatar != null ? param.txtAvatar : student.avatar}'/>" required></td>
        </tr>
        <tr>
            <td></td>
            <td>
                <button type="submit" id="btnSubmit">Save Student</button>
                <a href="${pageContext.request.contextPath}/studentListView">Cancel</a>
            </td>
        </tr>
    </table>
</form>

<c:if test="${param.error == 'notfound'}">
    <script>
        alert("ERROR: The requested student does not exist!");
        window.location.href = "${pageContext.request.contextPath}/studentListView";
    </script>
</c:if>

<script>
    // 💡 Script bắt lỗi realtime (Bê từ trang Add sang)
    function validateInput(inputId, errorId, requiredLength) {
        const input = document.getElementById(inputId);
        const errorText = document.getElementById(errorId);

        input.addEventListener('input', function() {
            this.value = this.value.replace(/[^0-9]/g, ''); // Chỉ cho nhập số
            if (this.value.length !== requiredLength && this.value.length > 0) {
                this.classList.add('input-error');
                errorText.style.display = 'block';
            } else {
                this.classList.remove('input-error');
                errorText.style.display = 'none';
            }
        });
    }

    validateInput('cccd', 'cccdError', 12);
    validateInput('phone', 'phoneError', 10);

    // 💡 Bắt sự kiện submit của form (Đổi id thành editForm)
    document.getElementById('editForm').addEventListener('submit', function(e) {
        const cccdLen = document.getElementById('cccd').value.length;
        const phoneLen = document.getElementById('phone').value.length;
        if (cccdLen !== 12 || phoneLen !== 10) {
            e.preventDefault();
            alert("Please double check your Citizen Identification Number (12 digits) and Phone Number (10 digits)!");
        }
    });
</script>

</body>
</html>