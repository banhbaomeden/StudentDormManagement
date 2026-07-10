package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.sql.Timestamp;

import dal.NotificationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Notification;
import model.User;

@WebServlet(name = "NotificationCreateController", urlPatterns = {"/notificationCreate"})
public class NotificationCreateController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();

        // Bơm dữ liệu thông báo cho Topbar
        dal.NotificationDAO notificationDAO = new dal.NotificationDAO();
        java.util.List<model.Notification> notifications = notificationDAO.getAllNotifications();
        request.setAttribute("notifications", notifications);

        request.getRequestDispatcher("view/notificationCreate.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.getSession();


        try {
            String title = request.getParameter("txtTitle");
            String content = request.getParameter("txtContent");

            if (title == null || title.trim().isEmpty() || content == null || content.trim().isEmpty()) {
                request.setAttribute("errorMessage", "Title and Content cannot be empty!");
                request.getRequestDispatcher("view/notificationCreate.jsp").forward(request, response);
                return;
            }

            Notification notification = new Notification(0, title, content, null);
            NotificationDAO notificationDAO = new NotificationDAO();
            boolean isSuccess = notificationDAO.addNotification(notification);

            if (isSuccess) {
                response.sendRedirect("notificationListView");
            } else {
                request.setAttribute("errorMessage","Add failed!");
                request.getRequestDispatcher("view/notificationCreate.jsp").forward(request, response);
            }
        } catch(IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("view/notificationCreate.jsp").forward(request, response);
        } catch(Exception e) {
            request.setAttribute("errorMessage", "Invalid Input!");
            request.getRequestDispatcher("view/notificationCreate.jsp").forward(request, response);
        }
    }
}