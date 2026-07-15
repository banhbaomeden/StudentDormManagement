package controller;

import dal.BillDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Bill;

import java.io.IOException;

@WebServlet(name = "StudentBillPayController", urlPatterns = {"/studentBillPay"})
public class StudentBillPayController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();

        String billIdStr = request.getParameter("billId");
        String targetStatus = request.getParameter("status"); // Hứng thêm status

        if (billIdStr == null || billIdStr.trim().isEmpty()) {
            response.sendRedirect("studentBillView?error=notfound");
            return;
        }

        try {
            int billId = Integer.parseInt(billIdStr);
            BillDAO billDAO = new BillDAO();
            Bill bill = billDAO.getBillById(billId);

            if (bill != null) {
                if (targetStatus != null && (targetStatus.equals("PAID") || targetStatus.equals("UNPAID"))) {
                    billDAO.updateBillStatus(billId, targetStatus); // Gọi hàm update
                    response.sendRedirect("studentBillView");
                } else {
                    response.sendRedirect("studentBillView?error=notfound");
                }
            } else {
                response.sendRedirect("studentBillView?error=notfound");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("studentBillView");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
    }
}