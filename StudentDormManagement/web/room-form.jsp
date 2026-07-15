<%@page import="model.Room"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Room room = (Room) request.getAttribute("room");
    boolean edit = room != null;
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title><%= edit ? "Sua phong" : "Them phong" %></title>
        <link rel="stylesheet" href="assets/app.css">
    </head>
    <body>
        <div class="layout">
            <aside class="sidebar">
                <h2>Dorm Admin</h2>
                <a href="HomeServlet">Dashboard</a>
                <a class="active" href="rooms">Quan ly phong</a>
                <a href="contracts">Quan ly hop dong</a>
            </aside>
            <main class="content narrow">
                <h1><%= edit ? "Sua phong" : "Them phong" %></h1>
                <form class="form" method="post" action="rooms?action=<%= edit ? "update" : "create" %>">
                    <input type="hidden" name="roomId" value="<%= edit ? room.getRoomId() : 0 %>">
                    <input type="hidden" name="imagePath" value="<%= edit && room.getImagePath() != null ? room.getImagePath() : "" %>">

                    <label>Ma phong
                        <input name="roomCode" required value="<%= edit ? room.getRoomCode() : "" %>">
                    </label>
                    <label>Dien tich
                        <input name="area" type="number" step="0.1" min="0" required value="<%= edit ? room.getArea() : "" %>">
                    </label>
                    <label>Suc chua
                        <input name="capacity" type="number" min="1" required value="<%= edit ? room.getCapacity() : "" %>">
                    </label>
                    <label>Gia phong
                        <input name="price" type="number" step="1000" min="0" required value="<%= edit ? room.getPrice() : "" %>">
                    </label>
                    <label>Trang thai
                        <select name="status">
                            <option value="EMPTY" <%= edit && "EMPTY".equals(room.getStatus()) ? "selected" : "" %>>Con trong</option>
                            <option value="RENTED" <%= edit && "RENTED".equals(room.getStatus()) ? "selected" : "" %>>Da thue</option>
                            <option value="MAINTENANCE" <%= edit && "MAINTENANCE".equals(room.getStatus()) ? "selected" : "" %>>Bao tri</option>
                        </select>
                    </label>
                    <div class="form-actions">
                        <button type="submit">Luu</button>
                        <a href="rooms">Quay lai</a>
                    </div>
                </form>
            </main>
        </div>
    </body>
</html>
