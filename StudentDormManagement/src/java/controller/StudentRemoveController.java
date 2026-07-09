package controller;

import java.io.IOException;

import dal.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;

@WebServlet(name = "StudentRemoveController", urlPatterns = {"/studentRemove"})
public class StudentRemoveController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
                // 💡 GỌI HÀM XÓA VÀ HỨNG KẾT QUẢ (True/False)
                boolean isDeleted = studentDAO.removeStudent(userId);

                if (isDeleted) {
                    // Xóa trót lọt (Giống trường hợp Trần Thị B)
                    response.sendRedirect("studentListView");
                } else {
                    // 💡 Xóa xịt do dính khóa ngoại Hợp Đồng/Bảo trì (Trường hợp Nguyễn Văn A)
                    response.sendRedirect("studentListView?error=constraint");
                }
            } else {
                response.sendRedirect("studentListView?error=notfound");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect("studentListView?error=notfound");
        }

    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}