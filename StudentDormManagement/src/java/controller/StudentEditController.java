package controller;

import java.io.IOException;
import java.sql.Date;
import dal.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;

@WebServlet(name = "StudentEditController", urlPatterns = {"/studentEdit"})
public class StudentEditController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // lay id
        int userId = Integer.parseInt(request.getParameter("id"));
        //lay student = id
        StudentDAO studentDAO = new StudentDAO();
        Student student = studentDAO.getStudentByUserId(userId);
        // ban student sang studentEdit.jsp (student.xxx)
        request.setAttribute("student", student);
        request.getRequestDispatcher("view/studentEdit.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int userId = Integer.parseInt(request.getParameter("txtUserId"));

        String fullName = request.getParameter("txtFullName");
        String gender = request.getParameter("txtGender");
        String dobStr = request.getParameter("txtDob");
        String cccd = request.getParameter("txtCccd");
        String school = request.getParameter("txtSchool");
        String phone = request.getParameter("txtPhone");
        String email = request.getParameter("txtEmail");
        String address = request.getParameter("txtAddress");
        String avatar = request.getParameter("txtAvatar");

        Student updatedStudent = new Student(0, userId, fullName, gender, Date.valueOf(dobStr), cccd, school, phone, email, address, avatar);

        StudentDAO dao = new StudentDAO();
        dao.updateStudent(updatedStudent);

        response.sendRedirect("studentListView");
    }
}