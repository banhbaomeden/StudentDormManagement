package controller;

import dao.ContractDAO;
import dao.RoomDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import model.Contract;

@WebServlet(name = "ContractServlet", urlPatterns = {"/contracts"})
public class ContractServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        ContractDAO contractDAO = new ContractDAO();

        if ("new".equals(action)) {
            request.setAttribute("students", contractDAO.getStudents());
            request.setAttribute("rooms", new RoomDAO().getAvailableRooms());
            request.getRequestDispatcher("/contract-form.jsp").forward(request, response);
            return;
        }

        if ("renew".equals(action)) {
            request.setAttribute("contract", contractDAO.findById(parseInt(request.getParameter("id"), 0)));
            request.getRequestDispatcher("/contract-renew.jsp").forward(request, response);
            return;
        }

        request.setAttribute("contracts", contractDAO.getContracts());
        request.getRequestDispatcher("/contracts.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        ContractDAO contractDAO = new ContractDAO();

        if ("cancel".equals(action)) {
            contractDAO.cancel(parseInt(request.getParameter("id"), 0));
            response.sendRedirect("contracts");
            return;
        }

        if ("renew".equals(action)) {
            int contractId = parseInt(request.getParameter("contractId"), 0);
            contractDAO.renew(contractId, Date.valueOf(request.getParameter("endDate")));
            response.sendRedirect("contracts");
            return;
        }

        Contract contract = new Contract();
        contract.setStudentId(parseInt(request.getParameter("studentId"), 0));
        contract.setRoomId(parseInt(request.getParameter("roomId"), 0));
        contract.setStartDate(Date.valueOf(request.getParameter("startDate")));
        contract.setEndDate(Date.valueOf(request.getParameter("endDate")));
        contract.setDeposit(parseDouble(request.getParameter("deposit"), 0));
        contractDAO.create(contract);
        response.sendRedirect("contracts");
    }

    private int parseInt(String input, int fallback) {
        try {
            return Integer.parseInt(input);
        } catch (Exception e) {
            return fallback;
        }
    }

    private double parseDouble(String input, double fallback) {
        try {
            return Double.parseDouble(input);
        } catch (Exception e) {
            return fallback;
        }
    }
}
