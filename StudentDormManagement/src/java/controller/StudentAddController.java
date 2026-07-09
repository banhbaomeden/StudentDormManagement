package controller;

import dal.StudentDAO;
import jakarta.servlet.http.HttpSession;
import model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

import java.io.IOException;
import java.sql.Date;

@WebServlet(name = "StudentAddController", urlPatterns = {"/studentAdd"})
public class StudentAddController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("account");

        if(currentUser == null){
            response.sendRedirect("login.jsp");
            return;
        }



        try {
            int userID = currentUser.getUserId();
            String fullName = request.getParameter("txtFullName");
            String gender = request.getParameter("txtGender");
            String dobStr = request.getParameter("txtDob");
            String cccd = request.getParameter("txtCccd");
            String school = request.getParameter("txtSchool");
            String phone = request.getParameter("txtPhone");
            String email = request.getParameter("txtEmail");
            String address = request.getParameter("txtAddress");
            String avatar = request.getParameter("txtAvatar");

            Student newStudent = new Student(0, userID, fullName, gender, Date.valueOf(dobStr), cccd, school, phone, email, address, avatar);

            StudentDAO dao = new StudentDAO();
            dao.addStudent(newStudent);

            response.sendRedirect("studentListView");

        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("errorMessage", "Invalid Input!");
            request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
        }
    }
}