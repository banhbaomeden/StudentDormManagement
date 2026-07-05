package controller;

import dao.UserDAO;
import model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        response.sendRedirect("login.jsp");
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String user = request.getParameter("txtUsername");
        String pass = request.getParameter("txtPassword");


        UserDAO dao = new UserDAO();
        User loggedInUser = dao.getAccount(user);

        if (loggedInUser != null && loggedInUser.getPassword().equals(pass)) {
            //Login thanh cong -> cap session
            HttpSession session = request.getSession();
            session.setAttribute("account", loggedInUser);

            if (loggedInUser.getRole().equals("STUDENT")) {
                response.sendRedirect("view/studentAdd.jsp");
            } else {
                response.sendRedirect("dashboard.jsp");
            }


        } else {
            request.setAttribute("errorMessage", "Invalid Username or Password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}