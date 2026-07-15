package controller;

import dal.BillDAO;
import dal.UtilityDAO;
import model.Bill;
import model.Utility;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;


@WebServlet(name = "StudentBillEditController", urlPatterns = {"/studentBillEdit"})
public class StudentBillEditController extends HttpServlet {
    private static final Logger logger = Logger.getLogger(StudentBillEditController.class.getName());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();

        String billIdStr = request.getParameter("billId");

        if (billIdStr == null || billIdStr.isEmpty()) {
            response.sendRedirect("studentBillView");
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
                UtilityDAO utilityDAO = new UtilityDAO();
                Utility utility = utilityDAO.getUtilityByRoomAndDate(bill.getRoomId(), bill.getMonth(), bill.getYear());

                String roomCode = billDAO.getRoomCodeById(bill.getRoomId());
                request.setAttribute("roomCode", roomCode);

                request.setAttribute("bill", bill);
                request.setAttribute("utility", utility);
                request.setAttribute("isEdit", true);
                request.getRequestDispatcher("view/studentBillEdit.jsp").forward(request, response);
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
        try {
            int billId = Integer.parseInt(request.getParameter("billId"));
            BillDAO billDAO = new BillDAO();
            Bill currentBill = billDAO.getBillById(billId);

            if (currentBill == null) {
                response.sendRedirect("studentBillView?error=notfound");
                return;
            }
            if ("PAID".equals(currentBill.getStatus())) {
                response.sendRedirect("studentBillView?error=paid");
                return;
            }

            int roomId = Integer.parseInt(request.getParameter("txtRoomId"));
            int electricOld = Integer.parseInt(request.getParameter("numElectricOld"));
            int electricNew = Integer.parseInt(request.getParameter("numElectricNew"));
            int waterOld = Integer.parseInt(request.getParameter("numWaterOld"));
            int waterNew = Integer.parseInt(request.getParameter("numWaterNew"));
            double internetFee = Double.parseDouble(request.getParameter("numInternetFee"));
            double serviceFee = Double.parseDouble(request.getParameter("numServiceFee"));

            double electricPrice = 3500;
            double waterPrice = 25000;

            double electricFee = (electricNew - electricOld) * electricPrice;
            double waterFee = (waterNew - waterOld) * waterPrice;


            double roomFee = billDAO.getRoomPrice(roomId);
            double total = roomFee + electricFee + waterFee + internetFee + serviceFee;

            // Update lại Bill
            Bill billToUpdate = new Bill();
            billToUpdate.setBillId(billId);
            billToUpdate.setElectricFee(electricFee);
            billToUpdate.setWaterFee(waterFee);
            billToUpdate.setInternetFee(internetFee);
            billToUpdate.setServiceFee(serviceFee);
            billToUpdate.setTotal(total);

            billDAO.updateBillInfo(billToUpdate);

            UtilityDAO utilityDAO = new UtilityDAO();
            utilityDAO.updateUtilityIndexes(roomId, currentBill.getMonth(), currentBill.getYear(), electricNew, waterNew);

            response.sendRedirect("studentBillView");

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
            response.sendRedirect("studentBillView");
        }
    }
}