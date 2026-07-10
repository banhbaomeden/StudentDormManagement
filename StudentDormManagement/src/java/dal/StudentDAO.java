package dal;

import model.Student;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO extends DBContext {

    public int countStudents(String keyword) {
        String sql = "SELECT COUNT(*) FROM Students WHERE ? = '' OR full_name LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            String key = keyword == null ? "" : keyword.trim();
            ps.setString(1, key);
            ps.setString(2, "%" + key + "%");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (Exception e) {
            // sua ngay
            e.printStackTrace();
        }
        return 0;
    }

    public List<Student> getStudents(String keyword, int page, int pageSize) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM Students WHERE ? = '' OR full_name LIKE ? ORDER BY student_id OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            String key = keyword == null ? "" : keyword.trim();
            ps.setString(1, key);
            ps.setString(2, "%" + key + "%");
            ps.setInt(3, Math.max(page - 1, 0) * pageSize);
            ps.setInt(4, pageSize);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapStudent(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean addStudent(Student newStudent) {
        String sql = "INSERT INTO Students(user_id, full_name, gender, dob, cccd, school, phone, email, address, avatar) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            setStudentParams(ps, newStudent);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public Student getStudentByUserId(int userId) {
        String sql = "SELECT * FROM Students WHERE user_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapStudent(rs);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateStudent(Student s) {
        String sql = "UPDATE Students SET full_name=?, gender=?, dob=?, cccd=?, school=?, phone=?, email=?, address=?, avatar=? WHERE user_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            setStudentParams(ps, s);
            ps.setInt(10, s.getUser_id());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean removeStudent(int userId) {
        String sql = "DELETE FROM Students WHERE user_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private void setStudentParams(PreparedStatement ps, Student s) throws Exception {
        ps.setInt(1, s.getUser_id());
        ps.setString(2, s.getFull_name());
        ps.setString(3, s.getGender());
        ps.setDate(4, s.getDob());
        ps.setString(5, s.getCccd());
        ps.setString(6, s.getSchool());
        ps.setString(7, s.getPhone());
        ps.setString(8, s.getEmail());
        ps.setString(9, s.getAddress());
        ps.setString(10, s.getAvatar());
    }

    private Student mapStudent(ResultSet rs) throws Exception {
        return new Student(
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
                rs.getString("avatar")
        );
    }
}