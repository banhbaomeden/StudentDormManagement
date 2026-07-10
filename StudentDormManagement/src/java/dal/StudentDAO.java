package dal;

import model.Student;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class StudentDAO extends DBContext {
    private static final Logger logger = Logger.getLogger(StudentDAO.class.getName());

    public int countStudents(String keyword) {
        String sql = "SELECT COUNT(*) FROM Students WHERE full_name LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + (keyword == null ? "" : keyword.trim()) + "%");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error counting students", e);
        }
        return 0;
    }

    public List<Student> getStudents(String keyword, int page, int pageSize, String sortCol, String sortDir) {
        List<Student> list = new ArrayList<>();

        // 1. Validate chống SQL Injection (Chỉ cho phép sort các cột này)
        String safeCol = "student_id";
        if ("full_name".equals(sortCol) || "gender".equals(sortCol) || "dob".equals(sortCol)) {
            safeCol = sortCol;
        }
        String safeDir = "ASC".equalsIgnoreCase(sortDir) ? "ASC" : "DESC";

        // 2. Câu SQL luôn ghim 'status ASC' ở đầu để INACTIVE nằm bẹp dưới cùng
        String sql = "SELECT * FROM Students WHERE full_name LIKE ? ORDER BY status ASC, " + safeCol + " " + safeDir + " OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + (keyword == null ? "" : keyword.trim()) + "%");
            ps.setInt(2, Math.max(page - 1, 0) * pageSize);
            ps.setInt(3, pageSize);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapStudent(rs));
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error getting students", e);
        }
        return list;
    }

    public boolean addStudent(Student newStudent) {
        String sql = "INSERT INTO Students(user_id, full_name, gender, dob, cccd, school, phone, email, address, avatar, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'ACTIVE')";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, newStudent.getUser_id());
            ps.setString(2, newStudent.getFull_name());
            ps.setString(3, newStudent.getGender());
            ps.setDate(4, newStudent.getDob());
            ps.setString(5, newStudent.getCccd());
            ps.setString(6, newStudent.getSchool());
            ps.setString(7, newStudent.getPhone());
            ps.setString(8, newStudent.getEmail());
            ps.setString(9, newStudent.getAddress());
            ps.setString(10, newStudent.getAvatar());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error adding student", e);
        }
        return false;
    }

    public Student getStudentByUserId(int userId) {
        String sql = "SELECT * FROM Students WHERE user_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapStudent(rs);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error getting student by user_id", e);
        }
        return null;
    }

    // UPDATE chỉ cập nhật thông tin + status khi nó đang được cho phép
    public boolean updateStudent(Student s) {
        String sql = "UPDATE Students SET full_name=?, gender=?, dob=?, cccd=?, school=?, phone=?, email=?, address=?, avatar=?, status=? WHERE user_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, s.getFull_name());
            ps.setString(2, s.getGender());
            ps.setDate(3, s.getDob());
            ps.setString(4, s.getCccd());
            ps.setString(5, s.getSchool());
            ps.setString(6, s.getPhone());
            ps.setString(7, s.getEmail());
            ps.setString(8, s.getAddress());
            ps.setString(9, s.getAvatar());
            ps.setString(10, s.getStatus());
            ps.setInt(11, s.getUser_id());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error updating student", e);
        }
        return false;
    }

    // 💡 Xóa mềm
    public boolean removeStudent(int userId) {
        String sql = "UPDATE Students SET status = 'INACTIVE' WHERE user_id = ? AND status = 'ACTIVE'";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error removing student", e);
        }
        return false;
    }

    // 💡 Hoàn tác xóa mềm
    public boolean restoreStudent(int userId) {
        String sql = "UPDATE Students SET status = 'ACTIVE' WHERE user_id = ? AND status = 'INACTIVE'";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error restoring student", e);
        }
        return false;
    }

    private Student mapStudent(ResultSet rs) throws Exception {
        return new Student(
                rs.getInt("student_id"), rs.getInt("user_id"), rs.getString("full_name"),
                rs.getString("gender"), rs.getDate("dob"), rs.getString("cccd"),
                rs.getString("school"), rs.getString("phone"), rs.getString("email"),
                rs.getString("address"), rs.getString("avatar"), rs.getString("status")
        );
    }

    public List<model.User> getUnassignedUsers() {
        List<model.User> list = new ArrayList<>();
        // Tìm các User là STUDENT và ID chưa tồn tại trong bảng Students
        String sql = "SELECT * FROM Users WHERE role = 'STUDENT' AND user_id NOT IN (SELECT user_id FROM Students WHERE user_id IS NOT NULL)";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                model.User u = new model.User();
                u.setUserId(rs.getInt("user_id"));
                u.setUsername(rs.getString("username"));
                list.add(u);
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error!", e);
        }
        return list;
    }
}