<%@page import="model.Contract"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Contract contract = (Contract) request.getAttribute("contract");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Gia han hop dong</title>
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
                <h1>Gia han hop dong</h1>
                <% if (contract == null) { %>
                <p>Khong tim thay hop dong.</p>
                <a href="contracts">Quay lai</a>
                <% } else { %>
                <form class="form" method="post" action="contracts?action=renew">
                    <input type="hidden" name="contractId" value="<%= contract.getContractId() %>">
                    <p><strong>Hop dong:</strong> #<%= contract.getContractId() %></p>
                    <p><strong>Sinh vien:</strong> <%= contract.getStudentName() %></p>
                    <p><strong>Phong:</strong> <%= contract.getRoomCode() %></p>
                    <label>Ngay ket thuc moi
                        <input type="date" name="endDate" required value="<%= contract.getEndDate() %>">
                    </label>
                    <div class="form-actions">
                        <button type="submit">Gia han</button>
                        <a href="contracts">Quay lai</a>
                    </div>
                </form>
                <% } %>
            </main>
        </div>
    </body>
</html>
