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

@WebServlet(name = "StudentBillViewController", urlPatterns = {"/studentBillView"})
public class StudentBillViewController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();

        BillDAO billDAO = new BillDAO();
        List<BillDetailDTO> list = billDAO.getAllBills();
        request.setAttribute("billList", list);

//        dal.NotificationDAO notificationDAO = new dal.NotificationDAO();
//        List<model.Notification> notifications = notificationDAO.getAllNotifications();
//        request.setAttribute("notifications", notifications);

        request.getRequestDispatcher("view/studentBillView.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
    }
}