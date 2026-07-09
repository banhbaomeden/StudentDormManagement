<%@page import="java.util.List"%>
<%@page import="model.Contract"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    List<Contract> contracts = (List<Contract>) request.getAttribute("contracts");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Quan ly hop dong</title>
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
            <main class="content">
                <div class="page-title">
                    <div>
                        <h1>Quan ly hop dong</h1>
                        <p>Tao, gia han, huy va xem danh sach hop dong.</p>
                    </div>
                    <a class="button" href="contracts?action=new">Tao hop dong</a>
                </div>
                <table>
                    <thead>
                        <tr>
                            <th>Ma HD</th>
                            <th>Sinh vien</th>
                            <th>Phong</th>
                            <th>Ngay bat dau</th>
                            <th>Ngay ket thuc</th>
                            <th>Dat coc</th>
                            <th>Trang thai</th>
                            <th>Thao tac</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% if (contracts == null || contracts.isEmpty()) { %>
                        <tr><td colspan="8" class="empty">Chua co hop dong.</td></tr>
                        <% } else { for (Contract contract : contracts) { %>
                        <tr>
                            <td>#<%= contract.getContractId() %></td>
                            <td><%= contract.getStudentName() == null ? "" : contract.getStudentName() %></td>
                            <td><%= contract.getRoomCode() == null ? "" : contract.getRoomCode() %></td>
                            <td><%= contract.getStartDate() %></td>
                            <td><%= contract.getEndDate() %></td>
                            <td><%= String.format("%,.0f", contract.getDeposit()) %></td>
                            <td><span class="badge"><%= contract.getStatus() %></span></td>
                            <td class="actions">
                                <a href="contracts?action=renew&id=<%= contract.getContractId() %>">Gia han</a>
                                <% if (!"CANCELLED".equals(contract.getStatus())) { %>
                                <form method="post" action="contracts?action=cancel&id=<%= contract.getContractId() %>" onsubmit="return confirm('Huy hop dong nay?')">
                                    <button type="submit">Huy</button>
                                </form>
                                <% } %>
                            </td>
                        </tr>
                        <% }} %>
                    </tbody>
                </table>
            </main>
        </div>
    </body>
</html>
