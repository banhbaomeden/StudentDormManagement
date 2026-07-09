package controller;

import java.io.IOException;
import java.time.LocalDate;

import dal.BillDAO;
import dal.UtilityDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Bill;
import model.Utility;

@WebServlet(name = "StudentBillCreateController", urlPatterns = {"/studentBillCreate"})
public class StudentBillCreateController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();

        String roomIdString = request.getParameter("roomId");

        if (roomIdString == null || roomIdString.trim().isEmpty()) {
            response.sendRedirect("studentBillView?error=notfound");
            return;
        }

        try {
            int roomId = Integer.parseInt(roomIdString);
            BillDAO billDAO = new BillDAO();

            if (!billDAO.isRoomExist(roomId)) {
                response.sendRedirect("studentBillView?error=notfound");
                return;
            }

            String monthStr = request.getParameter("month");
            String yearStr = request.getParameter("year");
            int month = (monthStr != null) ? Integer.parseInt(monthStr) : LocalDate.now().getMonthValue();
            int year = (yearStr != null) ? Integer.parseInt(yearStr) : LocalDate.now().getYear();

            int currentYear = LocalDate.now().getYear();
            int currentMonth = LocalDate.now().getMonthValue();

            if (year > currentYear) {
                year = currentYear;
            }
            if (year == currentYear && month > currentMonth) {
                month = currentMonth;
            }
            if (year < 2020) {
                year = 2020;
            }
            if (month < 1 || month > 12) {
                month = currentMonth;
            }

            boolean isExist = billDAO.isBillExist(roomId, month, year);

            UtilityDAO utilityDAO = new UtilityDAO();
            Utility lastMonthUtility = utilityDAO.getLatestUtility(roomId);
            Utility templateUtility = new Utility();
            if (lastMonthUtility != null) {
                templateUtility.setElectricOld(lastMonthUtility.getElectricNew());
                templateUtility.setWaterOld(lastMonthUtility.getWaterNew());
            } else {
                templateUtility.setElectricOld(0);
                templateUtility.setWaterOld(0);
            }

            request.setAttribute("roomId", roomId);
            request.setAttribute("month", month);
            request.setAttribute("year", year);
            request.setAttribute("utility", templateUtility);
            request.setAttribute("isExist", isExist); // 💡 Cờ quan trọng để làm xám form

            request.getRequestDispatcher("view/studentBillCreate.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect("studentBillView?error=notfound");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();
        try {
            int roomId = Integer.parseInt(request.getParameter("txtRoomId"));
            int month = Integer.parseInt(request.getParameter("txtMonth"));
            int year = Integer.parseInt(request.getParameter("txtYear"));

            BillDAO billDAO = new BillDAO();
            if (billDAO.isBillExist(roomId, month, year)) {
                request.setAttribute("errorMessage", "ERROR: This bill already exists in the system!");
                request.getRequestDispatcher("view/studentBillCreate.jsp").forward(request, response);
                return;
            }

            int electricOld = Integer.parseInt(request.getParameter("numElectricOld"));
            int electricNew = Integer.parseInt(request.getParameter("numElectricNew"));
            int waterOld = Integer.parseInt(request.getParameter("numWaterOld"));
            int waterNew = Integer.parseInt(request.getParameter("numWaterNew"));
            double internetFee = Double.parseDouble(request.getParameter("numInternetFee"));
            double serviceFee = Double.parseDouble(request.getParameter("numServiceFee"));

            if (electricNew < electricOld || waterNew < waterOld) {
                request.setAttribute("errorMessage", "Error: The NEW electricity/water meter reading must not be lower than the OLD reading!");
                request.getRequestDispatcher("view/studentBillCreate.jsp").forward(request, response);
                return;
            }

            //3.5k 1 so
            double electricPrice = 3500;
            //25k 1 khoi
            double waterPrice = 25000;

            double electricFee = (electricNew - electricOld) * electricPrice;
            double waterFee = (waterNew - waterOld) * waterPrice;
            double roomFee = billDAO.getRoomPrice(roomId);
            double total = roomFee + electricFee + waterFee + internetFee + serviceFee;

            Utility utility = new Utility(0, roomId, month, year, electricOld, electricNew, waterOld, waterNew, electricPrice, waterPrice);
            Bill bill = new Bill(0, roomId, month, year, roomFee, electricFee, waterFee, internetFee, serviceFee, total, "UNPAID");

            boolean isSuccess = billDAO.createMonthlyBill(utility, bill);

            if (isSuccess) {
                response.sendRedirect("studentBillView");
            } else {
                throw new IllegalArgumentException("Failed to create monthly bill");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Error: The index and fee fields cannot be blank and must be integers/real numbers!");
            request.getRequestDispatcher("view/studentBillCreate.jsp").forward(request, response);

        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("view/studentBillCreate.jsp").forward(request, response);

        } catch (Exception e) {
            request.setAttribute("errorMessage", "Unknown system error!");
            request.getRequestDispatcher("view/studentBillCreate.jsp").forward(request, response);
        }
    }
}