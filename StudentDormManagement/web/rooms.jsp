<%@page import="java.util.List"%>
<%@page import="model.Room"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    List<Room> rooms = (List<Room>) request.getAttribute("rooms");
    String keyword = (String) request.getAttribute("keyword");
    String status = (String) request.getAttribute("status");
    Integer pageNumber = (Integer) request.getAttribute("page");
    Integer totalPages = (Integer) request.getAttribute("totalPages");
    if (keyword == null) keyword = "";
    if (status == null) status = "";
    if (pageNumber == null) pageNumber = 1;
    if (totalPages == null) totalPages = 1;
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Quan ly phong</title>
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
            <main class="content">
                <div class="page-title">
                    <div>
                        <h1>Quan ly phong</h1>
                        <p>Danh sach phong, trang thai, tim kiem va phan trang.</p>
                    </div>
                    <a class="button" href="rooms?action=new">Them phong</a>
                </div>

                <form class="toolbar" method="get" action="rooms">
                    <input type="text" name="keyword" value="<%= keyword %>" placeholder="Tim theo ma phong">
                    <select name="status">
                        <option value="" <%= status.isEmpty() ? "selected" : "" %>>Tat ca trang thai</option>
                        <option value="EMPTY" <%= "EMPTY".equals(status) ? "selected" : "" %>>Con trong</option>
                        <option value="RENTED" <%= "RENTED".equals(status) ? "selected" : "" %>>Da thue</option>
                        <option value="MAINTENANCE" <%= "MAINTENANCE".equals(status) ? "selected" : "" %>>Bao tri</option>
                    </select>
                    <button type="submit">Tim kiem</button>
                </form>

                <table>
                    <thead>
                        <tr>
                            <th>Anh</th>
                            <th>Ma phong</th>
                            <th>Dien tich</th>
                            <th>Suc chua</th>
                            <th>Gia</th>
                            <th>Trang thai</th>
                            <th>Thao tac</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% if (rooms == null || rooms.isEmpty()) { %>
                        <tr><td colspan="7" class="empty">Chua co phong phu hop.</td></tr>
                        <% } else { for (Room room : rooms) { %>
                        <tr>
                            <td>
                                <% if (room.getImagePath() != null && !room.getImagePath().isEmpty()) { %>
                                <img class="thumb" src="<%= room.getImagePath() %>" alt="room">
                                <% } else { %>
                                <span class="no-image">No image</span>
                                <% } %>
                            </td>
                            <td><strong><%= room.getRoomCode() %></strong></td>
                            <td><%= room.getArea() %> m2</td>
                            <td><%= room.getCapacity() %></td>
                            <td><%= String.format("%,.0f", room.getPrice()) %></td>
                            <td><span class="badge"><%= room.getStatus() %></span></td>
                            <td class="actions">
                                <a href="rooms?action=edit&id=<%= room.getRoomId() %>">Sua</a>
                                <form method="post" action="rooms?action=delete&id=<%= room.getRoomId() %>" onsubmit="return confirm('Xoa phong nay?')">
                                    <button type="submit">Xoa</button>
                                </form>
                                <form class="upload" method="post" enctype="multipart/form-data" action="rooms?action=upload&id=<%= room.getRoomId() %>">
                                    <input type="file" name="image" accept="image/*" required>
                                    <button type="submit">Upload</button>
                                </form>
                            </td>
                        </tr>
                        <% }} %>
                    </tbody>
                </table>

                <div class="pagination">
                    <% for (int i = 1; i <= totalPages; i++) { %>
                    <a class="<%= i == pageNumber ? "current" : "" %>" href="rooms?keyword=<%= keyword %>&status=<%= status %>&page=<%= i %>"><%= i %></a>
                    <% } %>
                </div>
            </main>
        </div>
    </body>
</html>
