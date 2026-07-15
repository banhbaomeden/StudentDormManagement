package dao;

import dal.DBContext;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Contract;
import model.Student;

public class ContractDAO extends DBContext {

    public List<Contract> getContracts() {
        List<Contract> contracts = new ArrayList<>();
        String sql = "SELECT c.*, s.full_name, r.room_code "
                + "FROM Contracts c "
                + "LEFT JOIN Students s ON c.student_id = s.student_id "
                + "LEFT JOIN Rooms r ON c.room_id = r.room_id "
                + "ORDER BY c.contract_id DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                contracts.add(mapContract(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return contracts;
    }

    public Contract findById(int contractId) {
        String sql = "SELECT c.*, s.full_name, r.room_code "
                + "FROM Contracts c "
                + "LEFT JOIN Students s ON c.student_id = s.student_id "
                + "LEFT JOIN Rooms r ON c.room_id = r.room_id "
                + "WHERE c.contract_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, contractId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapContract(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean create(Contract contract) {
        String insert = "INSERT INTO Contracts(student_id, room_id, start_date, end_date, deposit, status) VALUES(?,?,?,?,?,'ACTIVE')";
        String updateRoom = "UPDATE Rooms SET status='RENTED' WHERE room_id=?";
        try {
            connection.setAutoCommit(false);
            try (PreparedStatement ps = connection.prepareStatement(insert)) {
                ps.setInt(1, contract.getStudentId());
                ps.setInt(2, contract.getRoomId());
                ps.setDate(3, contract.getStartDate());
                ps.setDate(4, contract.getEndDate());
                ps.setDouble(5, contract.getDeposit());
                ps.executeUpdate();
            }
            try (PreparedStatement ps = connection.prepareStatement(updateRoom)) {
                ps.setInt(1, contract.getRoomId());
                ps.executeUpdate();
            }
            connection.commit();
            return true;
        } catch (Exception e) {
            try {
                connection.rollback();
            } catch (Exception ignored) {
            }
            e.printStackTrace();
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (Exception ignored) {
            }
        }
        return false;
    }

    public boolean renew(int contractId, Date newEndDate) {
        String sql = "UPDATE Contracts SET end_date=?, status='ACTIVE' WHERE contract_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, newEndDate);
            ps.setInt(2, contractId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean cancel(int contractId) {
        Contract contract = findById(contractId);
        if (contract == null) {
            return false;
        }

        String cancel = "UPDATE Contracts SET status='CANCELLED' WHERE contract_id=?";
        String updateRoom = "UPDATE Rooms SET status='EMPTY' WHERE room_id=?";
        try {
            connection.setAutoCommit(false);
            try (PreparedStatement ps = connection.prepareStatement(cancel)) {
                ps.setInt(1, contractId);
                ps.executeUpdate();
            }
            try (PreparedStatement ps = connection.prepareStatement(updateRoom)) {
                ps.setInt(1, contract.getRoomId());
                ps.executeUpdate();
            }
            connection.commit();
            return true;
        } catch (Exception e) {
            try {
                connection.rollback();
            } catch (Exception ignored) {
            }
            e.printStackTrace();
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (Exception ignored) {
            }
        }
        return false;
    }

    public List<Student> getStudents() {
    List<Student> students = new ArrayList<>();
    String sql = "SELECT student_id, user_id, full_name, gender, dob, cccd, school, phone, email, address, avatar, status FROM Students ORDER BY full_name";
    try (PreparedStatement ps = connection.prepareStatement(sql)) {
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            students.add(new Student(
                rs.getInt("student_id"),
                rs.getInt("user_id"),
                rs.getString("full_name"),
                rs.getString("gender"),
                rs.getDate("dob"),
                rs.getString("cccd"),
                rs.getString("school"),
                rs.getString("phone"),
                rs.getString("email"),
                rs.getString("address"),
                rs.getString("avatar"),
                rs.getString("status")
            ));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return students;
}

    private Contract mapContract(ResultSet rs) throws Exception {
        Contract contract = new Contract();
        contract.setContractId(rs.getInt("contract_id"));
        contract.setStudentId(rs.getInt("student_id"));
        contract.setRoomId(rs.getInt("room_id"));
        contract.setStudentName(rs.getString("full_name"));
        contract.setRoomCode(rs.getString("room_code"));
        contract.setStartDate(rs.getDate("start_date"));
        contract.setEndDate(rs.getDate("end_date"));
        contract.setDeposit(rs.getDouble("deposit"));
        contract.setStatus(rs.getString("status"));
        return contract;
    }
}
