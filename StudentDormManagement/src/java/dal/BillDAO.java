package dal;

import model.Bill;
import model.BillDetailDTO;
import model.Utility;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BillDAO extends DBContext {
    private static final Logger logger = Logger.getLogger(BillDAO.class.getName());

    public double getRoomPrice(int roomId) {
        double price = 0;
        String sqlStatement = "SELECT price FROM rooms WHERE room_id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sqlStatement);
            ps.setInt(1, roomId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                price = rs.getDouble("price");
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return price;
    }

    public boolean createMonthlyBill(Utility utility, Bill bill) {
        String sqlUtility = "INSERT INTO Utilities (room_id, month, year, electric_old, electric_new, water_old, water_new, electric_price, water_price) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String sqlBill = "INSERT INTO Bills (room_id, month, year, room_fee, electric_fee, water_fee, internet_fee, service_fee, total, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 'Unpaid')";

        try {
            connection.setAutoCommit(false);

            PreparedStatement psUtility = connection.prepareStatement(sqlUtility);
            psUtility.setInt(1, utility.getRoomId());
            psUtility.setInt(2, utility.getMonth());
            psUtility.setInt(3, utility.getYear());
            psUtility.setDouble(4, utility.getElectricOld());
            psUtility.setDouble(5, utility.getElectricNew());
            psUtility.setDouble(6, utility.getWaterOld());
            psUtility.setDouble(7, utility.getWaterNew());
            psUtility.setDouble(8, utility.getElectricPrice());
            psUtility.setDouble(9, utility.getWaterPrice());

            psUtility.executeUpdate();

            PreparedStatement psBill = connection.prepareStatement(sqlBill);
            psBill.setInt(1, bill.getRoomId());
            psBill.setInt(2, bill.getMonth());
            psBill.setInt(3, bill.getYear());
            psBill.setDouble(4, bill.getRoomFee());
            psBill.setDouble(5, bill.getElectricFee());
            psBill.setDouble(6, bill.getWaterFee());
            psBill.setDouble(7, bill.getInternetFee());
            psBill.setDouble(8, bill.getServiceFee());
            psBill.setDouble(9, bill.getTotal());

            psBill.executeUpdate();

            connection.commit();
            return true;
        } catch (SQLException e) {
            try{
                connection.rollback();
            }catch(SQLException ex){
                logger.log(Level.SEVERE, "Database error occurred", e);
            }
            logger.log(Level.SEVERE, "Database error occurred", e);
            return false;
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Database error occurred", e);
            }
        }
    }

    public List<BillDetailDTO> getAllBills() {
        List<BillDetailDTO> list = new ArrayList<>();

        String sqlStatement = "SELECT b.bill_id, b.month, b.year, b.status, "
                + "b.room_fee, b.electric_fee, b.water_fee, b.internet_fee, b.service_fee, b.total, "
                + "r.room_code, ISNULL(s.full_name, 'No Tenant') AS student_name "
                + "FROM Bills b "
                + "JOIN Rooms r ON b.room_id = r.room_id "
                + "LEFT JOIN Contracts c ON r.room_id = c.room_id AND c.status = 'ACTIVE' "
                + "LEFT JOIN Students s ON c.student_id = s.student_id "
                + "ORDER BY b.year DESC, b.month DESC";

        try {
            PreparedStatement ps = connection.prepareStatement(sqlStatement);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                BillDetailDTO dto = new BillDetailDTO();
                dto.setBillId(rs.getInt("bill_id"));
                dto.setMonth(rs.getInt("month"));
                dto.setYear(rs.getInt("year"));
                dto.setStatus(rs.getString("status"));
                dto.setRoomFee(rs.getDouble("room_fee"));
                dto.setElectricFee(rs.getDouble("electric_fee"));
                dto.setWaterFee(rs.getDouble("water_fee"));
                dto.setInternetFee(rs.getDouble("internet_fee"));
                dto.setServiceFee(rs.getDouble("service_fee"));
                dto.setTotal(rs.getDouble("total"));
                dto.setRoomCode(rs.getString("room_code"));
                dto.setStudentName(rs.getString("student_name"));
                list.add(dto);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }

        return list;
    }

    public boolean updateBillStatus(int billId, String status) {
        String sql = "UPDATE Bills SET status = ? WHERE bill_id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, billId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return false;
    }

    public boolean isBillExist(int roomId, int month, int year) {
        String sql = "SELECT 1 FROM Bills WHERE room_id = ? AND month = ? AND year = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, roomId);
            ps.setInt(2, month);
            ps.setInt(3, year);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // Có data trả về true (đã tồn tại)
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return false;
    }

    public boolean deleteBillAndUtility(int billId) {
        String sqlSelect = "SELECT room_id, month, year FROM Bills WHERE bill_id = ?";
        String sqlDeleteBill = "DELETE FROM Bills WHERE bill_id = ?";
        String sqlDeleteUtility = "DELETE FROM Utilities WHERE room_id = ? AND month = ? AND year = ?";

        try {
            // Lấy thông tin
            PreparedStatement psSelect = connection.prepareStatement(sqlSelect);
            psSelect.setInt(1, billId);
            ResultSet rs = psSelect.executeQuery();

            if (rs.next()) {
                int roomId = rs.getInt("room_id");
                int month = rs.getInt("month");
                int year = rs.getInt("year");

                // Xóa Bill
                PreparedStatement psBill = connection.prepareStatement(sqlDeleteBill);
                psBill.setInt(1, billId);
                psBill.executeUpdate();

                // Xóa Utility đi kèm
                PreparedStatement psUtil = connection.prepareStatement(sqlDeleteUtility);
                psUtil.setInt(1, roomId);
                psUtil.setInt(2, month);
                psUtil.setInt(3, year);
                psUtil.executeUpdate();

                return true;
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return false;
    }

    public Bill getBillById(int billId) {
        String sql = "SELECT * FROM Bills WHERE bill_id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, billId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Bill(
                        rs.getInt("bill_id"), rs.getInt("room_id"), rs.getInt("month"),
                        rs.getInt("year"), rs.getDouble("room_fee"), rs.getDouble("electric_fee"),
                        rs.getDouble("water_fee"), rs.getDouble("internet_fee"),
                        rs.getDouble("service_fee"), rs.getDouble("total"), rs.getString("status")
                );
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return null;
    }

    public boolean updateBillInfo(Bill bill) {
        String sql = "UPDATE Bills SET electric_fee=?, water_fee=?, internet_fee=?, service_fee=?, total=? WHERE bill_id=?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setDouble(1, bill.getElectricFee());
            ps.setDouble(2, bill.getWaterFee());
            ps.setDouble(3, bill.getInternetFee());
            ps.setDouble(4, bill.getServiceFee());
            ps.setDouble(5, bill.getTotal());
            ps.setInt(6, bill.getBillId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return false;
    }

    public boolean isRoomExist(int roomId) {
        String sql = "SELECT 1 FROM Rooms WHERE room_id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, roomId);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // Trả về true nếu có phòng, false nếu phòng ma
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return false;
    }

}
