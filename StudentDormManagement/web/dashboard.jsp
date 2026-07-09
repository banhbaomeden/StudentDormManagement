<%-- 
    Document   : dashboard
    Created on : Jun 23, 2026, 11:09:21 AM
    Author     : admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Student Dorm Management</title>
        <link rel="stylesheet" href="assets/app.css">
    </head>
    <body>
        <div class="layout">
            <aside class="sidebar">
                <h2>Dorm Admin</h2>
                <a href="HomeServlet">Dashboard</a>
                <a href="rooms">Quan ly phong</a>
                <a href="contracts">Quan ly hop dong</a>
            </aside>
            <main class="content">
                <h1>Student Dorm Management</h1>
                <div class="grid">
                    <a class="tile" href="rooms">
                        <strong>Phong</strong>
                        <span>Xem, tim kiem, them, sua, xoa va upload anh phong.</span>
                    </a>
                    <a class="tile" href="contracts">
                        <strong>Hop dong</strong>
                        <span>Tao hop dong thue, gia han, huy va xem danh sach.</span>
                    </a>
                </div>
            </main>
        </div>
    </body>
</html>
