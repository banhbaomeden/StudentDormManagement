package dal;

import model.Student;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO extends DBContext {
    PreparedStatement st;
    ResultSet rs;

    //Load func
    public List<Student> getStudents() {
        List<Student> studentList = new ArrayList<>();
        try {
            String sqlStatement = "select * from Students";

            st = connection.prepareStatement(sqlStatement);
            rs = st.executeQuery();

            while (rs.next()) {
                try {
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
                }catch (IndexOutOfBoundsException e) {

                     int errId = rs.getInt("student_id");
                     System.out.println("Student with ID: " + errId + " because of junk data: " + e.getMessage());
                }
            }


        } catch (SQLException e) {
            System.out.println("SQLException: " + e.getMessage() + "Code: " + e.getErrorCode());
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        } return studentList;
    }

    // Add func
    public void addStudent(Student newStudent){
        try{
            String sqlStatement = " INSERT INTO Students(user_id, full_name, gender, dob, cccd, school, phone, email, address, avatar) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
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
        }catch (Exception e){
            System.out.println("Error at addStudent: " + e.getMessage());
        }
    }
}
