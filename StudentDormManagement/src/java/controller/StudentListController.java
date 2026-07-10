package controller;

import dal.StudentDAO;
import dal.NotificationDAO;
import model.Student;
import model.Notification;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "StudentListController", urlPatterns = {"/studentListView", "/studentSearch"})
public class StudentListController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();

        NotificationDAO notificationDAO = new NotificationDAO();
        List<Notification> notifications = notificationDAO.getAllNotifications();
        request.setAttribute("notifications", notifications);

        String keyword = request.getParameter("txtSearch");
        if (keyword == null) {
            keyword = "";
        }

        int page = 1;
        int pageSize = 10;
        String pageParam = request.getParameter("page");

        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                page = Integer.parseInt(pageParam);
                if (page < 1) page = 1;
            } catch (NumberFormatException e) {
                page = 1;
            }
        }

        String sortCol = request.getParameter("sortCol");
        String sortDir = request.getParameter("sortDir");
        if (sortCol == null) sortCol = "student_id";
        if (sortDir == null) sortDir = "DESC";

        StudentDAO dao = new StudentDAO();
        int totalRows = dao.countStudents(keyword);
        int totalPages = (int) Math.ceil((double) totalRows / pageSize);

        if (page > totalPages && totalPages > 0) {
            page = totalPages;
        }

        List<Student> students = dao.getStudents(keyword, page, pageSize, sortCol, sortDir);

        request.setAttribute("students", students);
        request.setAttribute("searchValue", keyword);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("sortCol", sortCol);
        request.setAttribute("sortDir", sortDir);

        request.getRequestDispatcher("view/studentListView.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
        doGet(request, response);
    }
}