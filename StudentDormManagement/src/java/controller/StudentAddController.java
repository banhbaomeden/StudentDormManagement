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
        StudentDAO studentDao = new StudentDAO();

        if ("STUDENT".equalsIgnoreCase(currentUser.getRole())) {
            Student existingStudent = studentDao.getStudentByUserId(currentUser.getUserId());
            if (existingStudent != null) {
                session.setAttribute("hasProfile", true);
                response.sendRedirect(request.getContextPath() + "/dashboard.jsp?msg=already_updated");
                return;
            }
        } else if ("OWNER".equalsIgnoreCase(currentUser.getRole())) {
            request.setAttribute("unassignedUsers", studentDao.getUnassignedUsers());
        }
        request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("account");
        StudentDAO studentDao = new StudentDAO();

        int targetUserId;

        if ("STUDENT".equalsIgnoreCase(currentUser.getRole())) {
            Student existingStudent = studentDao.getStudentByUserId(currentUser.getUserId());
            if (existingStudent != null) {
                response.sendRedirect(request.getContextPath() + "/dashboard.jsp?msg=already_updated");
                return;
            }
            targetUserId = currentUser.getUserId();
        } else {
            // Chủ trọ thì lấy ID từ cái Dropdown họ chọn trên giao diện
            String selectedUser = request.getParameter("targetUserId");
            if (selectedUser == null || selectedUser.trim().isEmpty()) {
                request.setAttribute("errorMessage", "Error: You must select a student account!");
                // Trả lại list để form không bị lỗi mờ dropdown
                request.setAttribute("unassignedUsers", studentDao.getUnassignedUsers());
                request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
                return;

            }
            targetUserId = Integer.parseInt(selectedUser);
        }


        try {


            String fullName = request.getParameter("txtFullName");
            String gender = request.getParameter("txtGender");
            String dobStr = request.getParameter("txtDob");
            String cccd = request.getParameter("txtCccd");
            String school = request.getParameter("txtSchool");
            String phone = request.getParameter("txtPhone");
            String email = request.getParameter("txtEmail");
            String address = request.getParameter("txtAddress");
            String avatar = request.getParameter("txtAvatar");
            String status = "ACTIVE";

            boolean isMissingData = (fullName == null || fullName.trim().isEmpty()) || (dobStr == null || dobStr.trim().isEmpty()) || (cccd == null || cccd.trim().isEmpty()) || (school == null || school.trim().isEmpty()) || (phone == null || phone.trim().isEmpty()) || (email == null || email.trim().isEmpty()) || (address == null || address.trim().isEmpty());

            if (isMissingData) {
                request.setAttribute("errorMessage", "Error: There is a blank or invalid data field!");
                request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
                return;
            }

            int userId = currentUser.getUserId();

            Student newStudent = new Student(0, targetUserId, fullName, gender, Date.valueOf(dobStr), cccd, school, phone, email, address, avatar, status);

            boolean isSuccess = studentDao.addStudent(newStudent);


            if (isSuccess) {
                if ("STUDENT".equalsIgnoreCase(currentUser.getRole())) {
                    session.setAttribute("hasProfile", true);
                }
                response.sendRedirect("studentListView");
            } else {
                request.setAttribute("errorMessage", "Add failed! System error occurred.");
                if("OWNER".equalsIgnoreCase(currentUser.getRole())) request.setAttribute("unassignedUsers", studentDao.getUnassignedUsers());
                request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
            }

        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("errorMessage", "Invalid Input!");
            if("OWNER".equalsIgnoreCase(currentUser.getRole())) request.setAttribute("unassignedUsers", studentDao.getUnassignedUsers());
            request.getRequestDispatcher("view/studentAdd.jsp").forward(request, response);
        }
    }
}