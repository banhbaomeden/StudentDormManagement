<%@page import="model.Room"%>
<%@page import="model.Student"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    List<Student> students = (List<Student>) request.getAttribute("students");
    List<Room> rooms = (List<Room>) request.getAttribute("rooms");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Tao hop dong</title>
        <link rel="stylesheet" href="assets/app.css">
    </head>
    <body>
        <div class="layout">
            <aside class="sidebar">
                <h2>Dorm Admin</h2>
                <a href="HomeServlet">Dashboard</a>
                <a href="rooms">Quan ly phong</a>
                <a class="active" href="contracts">Quan ly hop dong</a>
            </aside>
            <main class="content narrow">
                <h1>Tao hop dong thue</h1>
                <form class="form" method="post" action="contracts?action=create">
                    <label>Sinh vien
                        <select name="studentId" required>
                            <% if (students != null) { for (Student student : students) { %>
                            <option value="<%= student.getStudentId() %>"><%= student.getFullName() %></option>
                            <% }} %>
                        </select>
                    </label>
                    <label>Phong con trong
                        <select name="roomId" required>
                            <% if (rooms != null) { for (Room room : rooms) { %>
                            <option value="<%= room.getRoomId() %>"><%= room.getRoomCode() %> - <%= String.format("%,.0f", room.getPrice()) %></option>
                            <% }} %>
                        </select>
                    </label>
                    <label>Ngay bat dau
                        <input type="date" name="startDate" required>
                    </label>
                    <label>Ngay ket thuc
                        <input type="date" name="endDate" required>
                    </label>
                    <label>Tien dat coc
                        <input type="number" name="deposit" step="1000" min="0" required>
                    </label>
                    <div class="form-actions">
                        <button type="submit">Tao hop dong</button>
                        <a href="contracts">Quay lai</a>
                    </div>
                </form>
            </main>
        </div>
    </body>
</html>
