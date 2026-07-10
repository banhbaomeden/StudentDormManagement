package controller;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List; // Thêm import này

import dal.BillDAO;
import dal.UtilityDAO;
import dao.RoomDAO; // Thêm import RoomDAO nếu em có
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Bill;
import model.Utility;
import model.Room; // Thêm import Room nếu em có

@WebServlet(name = "StudentBillCreateController", urlPatterns = {"/studentBillCreate"})
public class StudentBillCreateController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getSession();

        BillDAO billDAO = new BillDAO();

        RoomDAO roomDAO = new RoomDAO();
        List<Room> allRooms = roomDAO.getRooms("", "RENTED", 1, 1000);
        request.setAttribute("roomList", allRooms);

        // Bơm dữ liệu thông báo cho Topbar
        dal.NotificationDAO notificationDAO = new dal.NotificationDAO();
        java.util.List<model.Notification> notifications = notificationDAO.getAllNotifications();
        request.setAttribute("notifications", notifications);

        String roomIdString = request.getParameter("roomId");
        int roomId = 0;

        try {
            if (roomIdString != null && !roomIdString.trim().isEmpty()) {
                roomId = Integer.parseInt(roomIdString);
                if (!billDAO.isRoomExist(roomId)) {
                    response.sendRedirect("studentBillView?error=notfound");
                    return;
                }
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

            boolean isExist = false;
            Utility templateUtility = new Utility();

            // CHỈ XỬ LÝ ĐIỆN NƯỚC KHI ĐÃ CHỌN ROOM
            if (roomId > 0) {
                isExist = billDAO.isBillExist(roomId, month, year);
                UtilityDAO utilityDAO = new UtilityDAO();
                Utility lastMonthUtility = utilityDAO.getLatestUtility(roomId);

                if (lastMonthUtility != null) {
                    templateUtility.setElectricOld(lastMonthUtility.getElectricNew());
                    templateUtility.setWaterOld(lastMonthUtility.getWaterNew());
                } else {
                    templateUtility.setElectricOld(0);
                    templateUtility.setWaterOld(0);
                }
            }

            request.setAttribute("roomId", roomId); // Có thể là 0 nếu chưa chọn
            request.setAttribute("month", month);
            request.setAttribute("year", year);
            request.setAttribute("utility", templateUtility);
            request.setAttribute("isExist", isExist);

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

            // 💡 CHECK LUÔN Ở ĐÂY NẾU CHƯA CHỌN PHÒNG MÀ BẤM SUBMIT
            if (roomId <= 0) {
                request.setAttribute("errorMessage", "Error: You must select a room first!");
                request.getRequestDispatcher("view/studentBillCreate.jsp").forward(request, response);
                return;
            }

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

            double electricPrice = 3500;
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