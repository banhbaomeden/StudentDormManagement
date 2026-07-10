package controller;

import dal.StudentDAO;
import dao.UserDAO; // Giả sử hàm getAccount em để trong file này
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Student;
import model.User;

import java.io.IOException;

@WebServlet(name = "LoginController", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Mở trang đăng nhập
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
        String user = request.getParameter("txtUsername");
        String pass = request.getParameter("txtPassword");

        UserDAO userDAO = new UserDAO();
        User currentUser = userDAO.getAccount(user);


        // 1. Kiểm tra tài khoản có tồn tại và đúng mật khẩu không
        if (currentUser != null && currentUser.getPassword().equals(pass)) {

            // 2. Đăng nhập thành công -> Lưu vào Session
            HttpSession session = request.getSession();
            session.setAttribute("account", currentUser);

            // 3. Phân luồng thông minh dựa vào Role
            if ("STUDENT".equalsIgnoreCase(currentUser.getRole())) {
                StudentDAO studentDAO = new StudentDAO();
                Student studentInfo = studentDAO.getStudentByUserId(currentUser.getUserId());

                if (studentInfo != null && "INACTIVE".equals(studentInfo.getStatus())) {
                    request.setAttribute("loginError", "Your account has been deactivated. Please contact your landlord to rent/restore your account!");
                    request.getRequestDispatcher("login.jsp").forward(request, response);
                    return;
                }


                if (studentInfo == null) {
                    // Sinh viên mới tinh -> Ép sang trang điền thông tin

                    response.sendRedirect(request.getContextPath() + "/studentAdd");
                } else {
                    // Đã có thông tin -> Cho vào Dashboard
                    response.sendRedirect(request.getContextPath() + "/dashboard.jsp");
                }
            } else if ("OWNER".equalsIgnoreCase(currentUser.getRole())) {
                // Chủ trọ -> Cho thẳng vào Dashboard
                response.sendRedirect("dashboard.jsp");
            } else {
                // Role không xác định
                response.sendRedirect("dashboard.jsp");
            }

        } else {
            // Đăng nhập thất bại
            request.setAttribute("errorMessage", "Tài khoản hoặc mật khẩu không đúng!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    } catch (Exception e) {
            // 🛡️ ÉP LỖI HIỂN THỊ RA MÀN HÌNH CHỨ KHÔNG ĐỂ TRẮNG
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().print("<h3 style='color:red;'>⚠️ Lỗi hệ thống: " + e.getMessage() + "</h3>");
            e.printStackTrace(); // In chi tiết ra console của IntelliJ
        }
    }
}