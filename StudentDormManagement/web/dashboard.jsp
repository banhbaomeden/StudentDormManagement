<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Dashboard & Kênh Test</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f6f9; padding: 20px; }
        .alert { padding: 15px; margin-bottom: 20px; border-radius: 5px; font-weight: bold; }
        .alert-danger { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        .alert-warning { background-color: #fff3cd; color: #856404; border: 1px solid #ffeeba; }
        .test-container { display: flex; gap: 20px; flex-wrap: wrap; }
        .test-box { flex: 1; min-width: 300px; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); border-top: 5px solid; }
        .box-owner { border-color: #007bff; }
        .box-student { border-color: #28a745; }
        .box-hacker { border-color: #dc3545; background-color: #fff3f3; }
        ul { line-height: 2.2; padding-left: 20px; }
        a { text-decoration: none; font-weight: 500; }
        a:hover { text-decoration: underline; font-weight: bold; }
        .tag { font-size: 11px; padding: 2px 6px; border-radius: 4px; color: white; margin-left: 5px; }
        .tag-ok { background: #28a745; }
        .tag-fail { background: #dc3545; }
        .tag-auth { background: #ffc107; color: black; }
    </style>
</head>
<body>

<c:if test="${param.error == 'accessdenied'}">
    <div class="alert alert-danger">⛔ BẢO MẬT: Bạn không có quyền truy cập chức năng của Chủ Trọ!</div>
</c:if>
<c:if test="${param.msg == 'already_updated'}">
    <div class="alert alert-warning">⚠️ THÔNG BÁO: Thông tin hồ sơ của bạn đã được cập nhật từ trước!</div>
</c:if>

<div style="background: #e2e3e5; padding: 15px; border-radius: 8px; margin-bottom: 20px;">
    <h2 style="margin: 0 0 5px 0;">🏠 Xin chào, ${sessionScope.account.username}!</h2>
    <p style="margin: 0;">Vai trò hệ thống: <strong style="color: #d32f2f;">${sessionScope.account.role}</strong></p>
    <p style="margin: 0; font-size: 13px; color: #555;">(Hãy test các link bên dưới tương ứng với Role của bạn để xem hệ thống phản hồi)</p>
</div>

<div class="test-container">
    <div class="test-box box-owner">
        <h3 style="color: #007bff; margin-top: 0;">👑 TEST: CHỦ TRỌ (OWNER)</h3>
        <ul>
            <li><a href="notificationListView" style="color: #007bff;">Xem danh sách Thông báo</a></li>
            <li><a href="notificationCreate" style="color: #007bff;">Mở form tạo Thông báo</a> <span class="tag tag-ok">Hợp lệ</span></li>
            <li><a href="studentListView" style="color: #007bff;">Xem danh sách Sinh viên</a></li>
            <li><a href="studentBillView" style="color: #007bff;">Xem quản lý Hóa đơn</a></li>
            <li><a href="studentBillCreate?roomId=1" style="color: #007bff;">Mở form tạo Hóa đơn (Phòng 1)</a></li>
        </ul>
    </div>

    <div class="test-box box-student">
        <h3 style="color: #28a745; margin-top: 0;">👨‍🎓 TEST: SINH VIÊN (STUDENT)</h3>
        <ul>
            <li><a href="notificationListView" style="color: #28a745;">Xem bảng Thông báo (Chỉ đọc)</a></li>
            <li><a href="studentAdd" style="color: #28a745;">Cập nhật thông tin cá nhân</a></li>
            <li><a href="studentBillView" style="color: #28a745;">Xem Hóa đơn của mình</a></li>
            <hr>
            <div style="font-size: 12px; color: #666; margin-bottom: 5px;">Thử vác quyền Sinh viên chọc phá Chủ trọ:</div>
            <li><a href="notificationCreate" style="color: #666;">Cố tình vào trang Tạo Thông báo</a> <span class="tag tag-fail">Bị chặn</span></li>
            <li><a href="studentRemove?id=2" style="color: #666;">Cố tình xoá Sinh viên (ID 2)</a> <span class="tag tag-fail">Bị chặn</span></li>
        </ul>
    </div>

    <div class="test-box box-hacker">
        <h3 style="color: #dc3545; margin-top: 0;">🔥 TEST: BẢO MẬT & LỖI</h3>
        <ul>
            <li><a href="notificationRemove?notificationdId=999" style="color: #dc3545;">Truyền sai tên biến (notificationdId)</a> <span class="tag tag-ok">Văng lỗi</span></li>
            <li><a href="notificationRemove?notificationId=99999" style="color: #dc3545;">Xóa thông báo không tồn tại (ID ảo)</a> <span class="tag tag-ok">Văng lỗi</span></li>
            <li><a href="studentBillCreate?roomId=999" style="color: #dc3545;">Tạo hóa đơn cho Phòng không tồn tại</a> <span class="tag tag-ok">Văng lỗi</span></li>
            <hr>
            <div style="font-size: 12px; color: #666; margin-bottom: 5px;">Mở Tab Ẩn danh (Chưa Login) và bấm:</div>
            <li><a href="notificationListView" target="_blank" style="color: #ef8157;">Truy cập thử trang bất kỳ</a> <span class="tag tag-auth">Về Login</span></li>
        </ul>
    </div>
</div>

</body>
</html>