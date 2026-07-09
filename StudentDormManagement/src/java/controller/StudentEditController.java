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
        request.getSession();

        String userIdStr = request.getParameter("id");

        if (userIdStr == null || userIdStr.trim().isEmpty()) {
            response.sendRedirect("studentListView?error=notfound");
            return;
        }

        try {
            int userId = Integer.parseInt(userIdStr);

            StudentDAO studentDAO = new StudentDAO();
            Student student = studentDAO.getStudentByUserId(userId);

            if (student != null) {
                request.setAttribute("student", student);
                request.getRequestDispatcher("view/studentEdit.jsp").forward(request, response);
            } else {
                response.sendRedirect("studentListView?error=notfound");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("studentListView?error=notfound");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
        try {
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

            boolean isMissingData = (fullName == null || fullName.trim().isEmpty()) || (dobStr == null || dobStr.trim().isEmpty()) || (cccd == null || cccd.trim().isEmpty()) || (phone == null || phone.trim().isEmpty()) || (school == null || school.trim().isEmpty()) || (email == null || email.trim().isEmpty()) || (address == null || address.trim().isEmpty()) || (avatar == null || avatar.trim().isEmpty());

            if (isMissingData) {
                throw new IllegalArgumentException("Required fields cannot be left blank!");
            }

            if (!cccd.matches("^[0-9]{12}$")) {
                throw new IllegalArgumentException("The citizen identification card must contain exactly 12 digits!");
            }
            if (!phone.matches("^[0-9]{10}$")) {
                throw new IllegalArgumentException("The phone number must consist of exactly 10 digits!");
            }

            Student updatedStudent = new Student(0, userId, fullName, gender, Date.valueOf(dobStr), cccd, school, phone, email, address, avatar);

            StudentDAO dao = new StudentDAO();
            boolean isSuccess = dao.updateStudent(updatedStudent);

            if (isSuccess) {
                response.sendRedirect("studentListView");
            } else {
                response.sendRedirect("studentListView?error=notfound");
            }
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("view/studentEdit.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("errorMessage", "Invalid Input! Please check your data again.");
            request.getRequestDispatcher("view/studentEdit.jsp").forward(request, response);
        }
    }
}