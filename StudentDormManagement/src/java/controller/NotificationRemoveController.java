package controller;

import java.io.IOException;
import java.io.PrintWriter;

import dal.NotificationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Notification;

@WebServlet(name = "NotificationRemoveController", urlPatterns = {"/notificationRemove"})
public class NotificationRemoveController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getSession();

        String notification_idStr = request.getParameter("notificationId");

        if (notification_idStr == null || notification_idStr.trim().isEmpty()) {
            response.sendRedirect("notificationListView?error=notfound");
            return;
        }
        try {
            int notification_id = Integer.parseInt(notification_idStr);
            NotificationDAO notificationDAO = new NotificationDAO();

                boolean isRemove = notificationDAO.removeNotification(notification_id);

                if (isRemove) {
                    response.sendRedirect("notificationListView");
                } else {
                    response.sendRedirect("notificationListView?error=constraint");
                }


        } catch (NumberFormatException e) {
            response.sendRedirect("notificationListView?error=notfound");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
    }
}