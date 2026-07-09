package controller;

import java.io.IOException;
import java.util.List;

import dal.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;

@WebServlet(name = "StudentSeachController", urlPatterns = {"/studentSearch"})
public class StudentSeachController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
        String keyword = request.getParameter("txtSearch");

        if (keyword == null) {
            keyword = "";
        }

        StudentDAO studentDAO = new StudentDAO();
        List<Student> foundStudent = studentDAO.searchStudentsByName(keyword.trim());
        request.setAttribute("students", foundStudent);
        request.setAttribute("searchValue", keyword);
        request.getRequestDispatcher("view/studentListView.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
    }
}