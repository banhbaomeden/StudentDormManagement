<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Add New Student</title>
    <style>
        table {
            border-collapse: collapse;
        }

        td {
            padding: 8px;
        }

        label {
            font-weight: bold;
        }

        input[type="text"], input[type="date"], input[type="email"] {
            width: 250px;
            padding: 5px;
        }

        .error {
            color: red;
            font-weight: bold;
        }
    </style>
</head>
<body>

<h2>Add New Student</h2>

<p class="error">${errorMessage}</p>

<form action="${pageContext.request.contextPath}/studentAdd" method="POST">
    <table>
        <tr>
            <td><label for="fullName">Full Name:</label></td>
            <td><input type="text" id="fullName" name="txtFullName" required></td>
        </tr>
        <tr>
            <td><label>Gender:</label></td>
            <td>
                <input type="radio" id="male" name="txtGender" value="Nam" checked><label for="male"> Male</label>
                <input type="radio" id="female" name="txtGender" value="Nu"><label for="female"> Female</label>
            </td>
        </tr>
        <tr>
            <td><label for="dob">Date of Birth:</label></td>
            <td><input type="date" id="dob" name="txtDob" required></td>
        </tr>
        <tr>
            <td><label for="cccd">CCCD:</label></td>
            <td><input type="text" id="cccd" name="txtCccd" required placeholder="12 digits"></td>
        </tr>
        <tr>
            <td><label for="school">School:</label></td>
            <td><input type="text" id="school" name="txtSchool" required></td>
        </tr>
        <tr>
            <td><label for="phone">Phone:</label></td>
            <td><input type="text" id="phone" name="txtPhone" required placeholder="10 digits"></td>
        </tr>
        <tr>
            <td><label for="email">Email:</label></td>
            <td><input type="email" id="email" name="txtEmail" required></td>
        </tr>
        <tr>
            <td><label for="address">Address:</label></td>
            <td><input type="text" id="address" name="txtAddress" required></td>
        </tr>
        <tr>
            <td><label for="avatar">Avatar:</label></td>
            <td><input type="text" id="avatar" name="txtAvatar" value="avatar.png" required></td>
        </tr>
        <tr>
            <td></td>
            <td>
                <button type="submit">Save Student</button>
                <a href="studentListView">Cancel</a>
            </td>
        </tr>
    </table>
</form>

</body>
</html>