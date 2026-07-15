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
        String sql = "SELECT price FROM rooms WHERE room_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("price");
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting room price", e);
        }
        return 0;
    }

    public boolean createMonthlyBill(Utility utility, Bill bill) {
        String sqlUtility = "INSERT INTO Utilities (room_id, month, year, electric_old, electric_new, water_old, water_new, electric_price, water_price) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String sqlBill = "INSERT INTO Bills (room_id, month, year, room_fee, electric_fee, water_fee, internet_fee, service_fee, total, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 'Unpaid')";

        try {
            connection.setAutoCommit(false);
            try (PreparedStatement stUtility = connection.prepareStatement(sqlUtility);
                 PreparedStatement stBill = connection.prepareStatement(sqlBill)) {

                stUtility.setInt(1, utility.getRoomId());
                stUtility.setInt(2, utility.getMonth());
                stUtility.setInt(3, utility.getYear());
                stUtility.setDouble(4, utility.getElectricOld());
                stUtility.setDouble(5, utility.getElectricNew());
                stUtility.setDouble(6, utility.getWaterOld());
                stUtility.setDouble(7, utility.getWaterNew());
                stUtility.setDouble(8, utility.getElectricPrice());
                stUtility.setDouble(9, utility.getWaterPrice());
                stUtility.executeUpdate();

                stBill.setInt(1, bill.getRoomId());
                stBill.setInt(2, bill.getMonth());
                stBill.setInt(3, bill.getYear());
                stBill.setDouble(4, bill.getRoomFee());
                stBill.setDouble(5, bill.getElectricFee());
                stBill.setDouble(6, bill.getWaterFee());
                stBill.setDouble(7, bill.getInternetFee());
                stBill.setDouble(8, bill.getServiceFee());
                stBill.setDouble(9, bill.getTotal());
                stBill.executeUpdate();

                connection.commit();
                return true;
            } catch (SQLException e) {
                connection.rollback();
                logger.log(Level.SEVERE, "Transaction failed, rolled back", e);
                return false;
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database connection error during transaction", e);
            return false;
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Failed to reset auto-commit", e);
            }
        }
    }

    public int countBills() {
        String sql = "SELECT COUNT(*) FROM Bills";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error counting bills", e);
        }
        return 0;
    }

    public List<BillDetailDTO> getBills(int page, int pageSize) {
        List<BillDetailDTO> list = new ArrayList<>();
        String sql = "SELECT b.bill_id, b.month, b.year, b.status, b.room_fee, b.electric_fee, b.water_fee, " +
                "b.internet_fee, b.service_fee, b.total, r.room_code, ISNULL(s.full_name, 'No Tenant') AS student_name " +
                "FROM Bills b JOIN Rooms r ON b.room_id = r.room_id " +
                "LEFT JOIN Contracts c ON r.room_id = c.room_id AND c.status = 'ACTIVE' " +
                "LEFT JOIN Students s ON c.student_id = s.student_id " +
                "ORDER BY b.year DESC, b.month DESC OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, Math.max(page - 1, 0) * pageSize);
            ps.setInt(2, pageSize);
            try (ResultSet rs = ps.executeQuery()) {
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
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting bills page", e);
        }
        return list;
    }

    public List<BillDetailDTO> getAllBills() {
        List<BillDetailDTO> list = new ArrayList<>();
        String sql = "SELECT b.bill_id, b.month, b.year, b.status, b.room_fee, b.electric_fee, b.water_fee, " +
                "b.internet_fee, b.service_fee, b.total, r.room_code, ISNULL(s.full_name, 'No Tenant') AS student_name " +
                "FROM Bills b JOIN Rooms r ON b.room_id = r.room_id " +
                "LEFT JOIN Contracts c ON r.room_id = c.room_id AND c.status = 'ACTIVE' " +
                "LEFT JOIN Students s ON c.student_id = s.student_id " +
                "ORDER BY b.year DESC, b.month DESC";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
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
            logger.log(Level.SEVERE, "Error getting all bills", e);
        }
        return list;
    }

    public boolean updateBillStatus(int billId, String status) {
        String sql = "UPDATE Bills SET status = ? WHERE bill_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, billId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error updating bill status", e);
        }
        return false;
    }

    public boolean isBillExist(int roomId, int month, int year) {
        String sql = "SELECT 1 FROM Bills WHERE room_id = ? AND month = ? AND year = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            ps.setInt(2, month);
            ps.setInt(3, year);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error checking bill existence", e);
        }
        return false;
    }

    public boolean deleteBillAndUtility(int billId) {
        String sqlSelect = "SELECT room_id, month, year FROM Bills WHERE bill_id = ?";
        String sqlDeleteBill = "DELETE FROM Bills WHERE bill_id = ?";
        String sqlDeleteUtility = "DELETE FROM Utilities WHERE room_id = ? AND month = ? AND year = ?";

        try (PreparedStatement psSelect = connection.prepareStatement(sqlSelect)) {
            psSelect.setInt(1, billId);
            try (ResultSet rs = psSelect.executeQuery()) {
                if (rs.next()) {
                    int roomId = rs.getInt("room_id");
                    int month = rs.getInt("month");
                    int year = rs.getInt("year");

                    try (PreparedStatement psBill = connection.prepareStatement(sqlDeleteBill);
                         PreparedStatement psUtil = connection.prepareStatement(sqlDeleteUtility)) {

                        psBill.setInt(1, billId);
                        psBill.executeUpdate();

                        psUtil.setInt(1, roomId);
                        psUtil.setInt(2, month);
                        psUtil.setInt(3, year);
                        psUtil.executeUpdate();

                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error deleting bill and utility", e);
        }
        return false;
    }

    public Bill getBillById(int billId) {
        String sql = "SELECT * FROM Bills WHERE bill_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, billId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Bill(
                            rs.getInt("bill_id"), rs.getInt("room_id"), rs.getInt("month"), rs.getInt("year"),
                            rs.getDouble("room_fee"), rs.getDouble("electric_fee"), rs.getDouble("water_fee"),
                            rs.getDouble("internet_fee"), rs.getDouble("service_fee"), rs.getDouble("total"),
                            rs.getString("status")
                    );
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting bill by id", e);
        }
        return null;
    }

    public boolean updateBillInfo(Bill bill) {
        String sql = "UPDATE Bills SET electric_fee=?, water_fee=?, internet_fee=?, service_fee=?, total=? WHERE bill_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, bill.getElectricFee());
            ps.setDouble(2, bill.getWaterFee());
            ps.setDouble(3, bill.getInternetFee());
            ps.setDouble(4, bill.getServiceFee());
            ps.setDouble(5, bill.getTotal());
            ps.setInt(6, bill.getBillId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error updating bill info", e);
        }
        return false;
    }

    public boolean isRoomExist(int roomId) {
        String sql = "SELECT 1 FROM Rooms WHERE room_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error checking room existence", e);
        }
        return false;
    }
    public String getRoomCodeById(int roomId) {
        String sql = "SELECT room_code FROM Rooms WHERE room_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("room_code");
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting room code", e);
        }
        return "Unknown";
    }

    public List<BillDetailDTO> getBillsByStudentUserId(int userId) {
        List<BillDetailDTO> list = new ArrayList<>();
        String sql = "SELECT b.bill_id, b.month, b.year, b.status, b.room_fee, b.electric_fee, b.water_fee, " +
                "b.internet_fee, b.service_fee, b.total, r.room_code, s.full_name AS student_name " +
                "FROM Bills b " +
                "JOIN Rooms r ON b.room_id = r.room_id " +
                "JOIN Contracts c ON r.room_id = c.room_id AND c.status = 'ACTIVE' " +
                "JOIN Students s ON c.contract_id = s.student_id " + // Hoặc c.student_id tùy cấu trúc FK của bạn
                "WHERE s.user_id = ? " +
                "ORDER BY b.year DESC, b.month DESC";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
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
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting student bills", e);
        }
        return list;
    }
}