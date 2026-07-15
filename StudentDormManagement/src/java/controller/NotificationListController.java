package controller;

import java.io.IOException;
import java.util.List;

import dal.NotificationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Notification;

@WebServlet(name = "NotificationListController", urlPatterns = {"/notificationListView"})
public class NotificationListController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();

        NotificationDAO dao = new NotificationDAO();

        // 1. Khởi tạo thông số phân trang
        int page = 1;
        int pageSize = 10; // Cài đặt 10 thông báo trên 1 trang
        String pageParam = request.getParameter("page");

        // Bắt lỗi nếu ai đó cố tình gõ URL bậy bạ (ví dụ: ?page=abc hoặc ?page=-5)
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                page = Integer.parseInt(pageParam);
                if (page < 1) page = 1;
            } catch (NumberFormatException e) {
                page = 1;
            }
        }

        // 2. Lấy tổng số lượng và tính số trang
        int totalRows = dao.countNotifications();
        int totalPages = (int) Math.ceil((double) totalRows / pageSize);

        // Ép về trang cuối nếu user cố tình gõ số trang vượt quá giới hạn
        if (page > totalPages && totalPages > 0) {
            page = totalPages;
        }

// 1. Lấy TẤT CẢ thông báo để nạp cho cái chuông ở Topbar
        List<Notification> allNotifications = dao.getAllNotifications();
        request.setAttribute("notifications", allNotifications);

// 2. Lấy thông báo THEO TRANG để nạp cho cái Bảng ở dưới
        List<Notification> pagedNotifications = dao.getNotifications(page, pageSize);
        request.setAttribute("pagedNotifications", pagedNotifications); // 💡 Dùng tên biến mới

// 3. Set phân trang
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.getRequestDispatcher("view/notificationListView.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
        doGet(request, response);
    }
}