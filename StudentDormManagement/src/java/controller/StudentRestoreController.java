package controller;
import dal.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "StudentRestoreController", urlPatterns = {"/studentRestore"})
public class StudentRestoreController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        StudentDAO dao = new StudentDAO();
        dao.restoreStudent(id); // Gọi hàm Undo
        response.sendRedirect("studentListView");
    }
}