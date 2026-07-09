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
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("account");

        if ("STUDENT".equalsIgnoreCase(currentUser.getRole())) {
            StudentDAO dao = new StudentDAO();
            Student existingStudent = dao.getStudentByUserId(currentUser.getUserId());

            if (existingStudent != null) {
                // -> DASHBOARD
                response.sendRedirect(request.getContextPath() + "/dashboard.jsp?msg=already_updated");
                return;
            }
        }
        request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("account");

        if ("STUDENT".equalsIgnoreCase(currentUser.getRole())) {
            StudentDAO dao = new StudentDAO();
            Student existingStudent = dao.getStudentByUserId(currentUser.getUserId());

            if (existingStudent != null) {
                // -> DASHBOARD
                response.sendRedirect(request.getContextPath() + "/dashboard.jsp?msg=already_updated");
                return;
            }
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

            boolean isMissingData = (fullName == null || fullName.trim().isEmpty()) || (dobStr == null || dobStr.trim().isEmpty()) || (cccd == null || cccd.trim().isEmpty()) || (school == null || school.trim().isEmpty()) || (phone == null || phone.trim().isEmpty()) || (email == null || email.trim().isEmpty()) || (address == null || address.trim().isEmpty());

            if (isMissingData) {
                request.setAttribute("errorMessage", "Error: There is a blank or invalid data field!");
                request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
                return;
            }

            Student newStudent = new Student(0, userID, fullName, gender, Date.valueOf(dobStr), cccd, school, phone, email, address, avatar);

            StudentDAO dao = new StudentDAO();
            boolean isSuccess = dao.addStudent(newStudent);

            if (isSuccess) {
                response.sendRedirect("studentListView");
            } else {
                request.setAttribute("errorMessage", "Add failed! Student data might already exist or a system error occurred.");
                request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
            }

        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("errorMessage", "Invalid Input!");
            request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
        }
    }
}