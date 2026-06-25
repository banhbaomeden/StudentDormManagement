/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dal.DBContext;
import model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author admin
 */
public class UserDAO extends DBContext {

    //Hàm tìm user theo username
    public User findByUsername(String username) {
        String sql = "SELECT * FROM Users WHERE username = ?";

        try {
            //Tạo đối tượng PreparedStatement
            PreparedStatement ps = connection.prepareStatement(sql);
            //đặt tham số tên người dùng
            ps.setString(1, username);
            //Thực hiện truy vấn
            ResultSet rs = ps.executeQuery();
            //check xem dữ liệu có tồn tại hay không
            if (rs.next()) {
                //Tạo đối tượng người dùng
                User user = new User();
                //Mapping từ ResultSet đến User model
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setPhone(rs.getString("phone"));
                user.setAvatar(rs.getString("avatar"));
                user.setRole(rs.getString("role"));
                user.setStatus(rs.getBoolean("status"));

                return user;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        //return null nếu không tìm thấy user
        return null;
    }
}
