package controller;

import java.io.IOException;

import dal.BillDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Bill;

@WebServlet(name = "StudentBillDeleteController", urlPatterns = {"/studentBillDelete"})
public class StudentBillDeleteController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();

        String billIdStr = request.getParameter("billId");

        if (billIdStr == null || billIdStr.trim().isEmpty()) {
            response.sendRedirect("studentBillView?error=notfound");
            return;
        }

        try {
            int billId = Integer.parseInt(billIdStr);
            BillDAO billDAO = new BillDAO();
            Bill bill = billDAO.getBillById(billId);

            if (bill != null) {
                if ("PAID".equals(bill.getStatus())) {
                    response.sendRedirect("studentBillView?error=paid");
                    return;
                }
                billDAO.deleteBillAndUtility(billId);
                response.sendRedirect("studentBillView");
            } else {
                response.sendRedirect("studentBillView?error=notfound");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("studentBillView");
        }

    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
    }
}
