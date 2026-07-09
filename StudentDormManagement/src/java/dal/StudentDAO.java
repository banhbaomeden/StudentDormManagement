package dal;

import model.Student;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class StudentDAO extends DBContext {
    private static final Logger logger = Logger.getLogger(StudentDAO.class.getName());
    PreparedStatement st;
    ResultSet rs;

    //Load func
    public List<Student> getStudents() {
        List<Student> studentList = new ArrayList<>();
        String sqlStatement = "select * from Students";

        try {
            st = connection.prepareStatement(sqlStatement);
            rs = st.executeQuery();
            while (rs.next()) {

                int student_id = rs.getInt("student_id");
                int user_id = rs.getInt("user_id");
                String full_name = rs.getString("full_name");
                String gender = rs.getString("gender");
                Date dob = rs.getDate("dob");
                String cccd = rs.getString("cccd");
                String school = rs.getString("school");
                String phone = rs.getString("phone");
                String email = rs.getString("email");
                String address = rs.getString("address");
                String avatar = rs.getString("avatar");

                Student student = new Student(student_id, user_id, full_name, gender, dob, cccd, school, phone, email, address, avatar);
                studentList.add(student);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "An error occurred while loading the Student list!", e);
        }
        return studentList;
    }

    // Add func
    public boolean addStudent(Student newStudent) {
        String sqlStatement = " INSERT INTO Students(user_id, full_name, gender, dob, cccd, school, phone, email, address, avatar) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        try {
            st = connection.prepareStatement(sqlStatement);

            st.setInt(1, newStudent.getUser_id());
            st.setString(2, newStudent.getFull_name());
            st.setString(3, newStudent.getGender());
            st.setDate(4, newStudent.getDob());
            st.setString(5, newStudent.getCccd());
            st.setString(6, newStudent.getSchool());
            st.setString(7, newStudent.getPhone());
            st.setString(8, newStudent.getEmail());
            st.setString(9, newStudent.getAddress());
            st.setString(10, newStudent.getAvatar());

            st.executeUpdate();
            return true;
        } catch (SQLException e){
            logger.log(Level.SEVERE, "An error occurred while add new Student!", e);
            return false;
        }
    }

    //Load by UserID
    public Student getStudentByUserId(int userId) {
        String sqlStatement = "SELECT * FROM Students WHERE user_id = ?";
        try {
            st = connection.prepareStatement(sqlStatement);
            st.setInt(1, userId);
            rs = st.executeQuery();
            if (rs.next()) {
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
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return null;
    }

    //Update Func
    public boolean updateStudent(Student s) {
        String sql = "UPDATE Students SET full_name=?, gender=?, dob=?, cccd=?, school=?, phone=?, email=?, address=?, avatar=? WHERE user_id=?";
        try {
            st = connection.prepareStatement(sql);
            st.setString(1, s.getFull_name());
            st.setString(2, s.getGender());
            st.setDate(3, (java.sql.Date) s.getDob());
            st.setString(4, s.getCccd());
            st.setString(5, s.getSchool());
            st.setString(6, s.getPhone());
            st.setString(7, s.getEmail());
            st.setString(8, s.getAddress());
            st.setString(9, s.getAvatar());
            st.setInt(10, s.getUser_id());

            st.executeUpdate();
            return true;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
            return false;
        }
    }

    //Delete Func
    public boolean removeStudent(int userId) {
        String sql = "DELETE FROM Students WHERE user_id = ?";
        try {
            st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.executeUpdate();
            return true;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
            return false;
        }
    }

    //Find Func
    public List<Student> searchStudentsByName(String keyword) {
        List<Student> list = new ArrayList<>();
        // Tìm kiếm không phân biệt hoa thường với toán tử LIKE
        String sql = "SELECT * FROM Students WHERE full_name LIKE ?";
        try {
            st = connection.prepareStatement(sql);
            // Nhét dấu % vào hai đầu để tìm kiếm chứa ký tự đó
            st.setString(1, "%" + keyword + "%");
            rs = st.executeQuery();
            while (rs.next()) {
                list.add(new Student(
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
                ));
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return list;
    }
}
