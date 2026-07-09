package controller;

import dal.StudentDAO;
import model.Student;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

@WebServlet(name = "StudentListController", urlPatterns = {"/studentListView"})
public class StudentListController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();

        StudentDAO dao = new StudentDAO();
        List<Student> student = dao.getStudents();

        request.setAttribute("students", student);

        request.getRequestDispatcher("view/studentListView.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
        doGet(request, response);
    }
}