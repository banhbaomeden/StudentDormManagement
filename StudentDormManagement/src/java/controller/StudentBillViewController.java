package controller;

import java.io.IOException;
import java.util.List;

import dal.BillDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.BillDetailDTO;
import model.User;

@WebServlet(name = "StudentBillViewController", urlPatterns = {"/studentBillView"})
public class StudentBillViewController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        jakarta.servlet.http.HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("account");

        BillDAO billDAO = new BillDAO();
        List<BillDetailDTO> list;

        // Phân quyền tầng dữ liệu (Data-level Security)
        if ("OWNER".equalsIgnoreCase(currentUser.getRole())) {
            // Chủ trọ xem thoải mái
            list = billDAO.getAllBills();
        } else {
            // Sinh viên chỉ được xem bill của chính mình dựa vào userId trong session
            list = billDAO.getBillsByStudentUserId(currentUser.getUserId());
        }

        request.setAttribute("billList", list);

        dal.NotificationDAO notificationDAO = new dal.NotificationDAO();
        List<model.Notification> notifications = notificationDAO.getAllNotifications();
        request.setAttribute("notifications", notifications);

        request.getRequestDispatcher("view/studentBillView.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
    }
}