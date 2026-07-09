package dal;

import model.Notification;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class NotificationDAO extends DBContext {
    private static final Logger logger = Logger.getLogger(NotificationDAO.class.getName());
    PreparedStatement st;
    ResultSet rs;

    public List<Notification> getAllNotifications() {
        List<Notification> notificationsList = new ArrayList<>();
        String sqlStatement = "SELECT * FROM Notifications ORDER BY created_at DESC";
        try {
            st = connection.prepareStatement(sqlStatement);
            rs = st.executeQuery();

            while (rs.next()) {
                int notification_id = rs.getInt("notification_id");
                String title = rs.getString("title");
                String content = rs.getString("content");
                Timestamp created_at = rs.getTimestamp("created_at");

                Notification notification = new Notification(notification_id, title, content, created_at);
                notificationsList.add(notification);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "An error occurred while loading the Notification!", e);
        }
        return notificationsList;
    }

    public boolean addNotification(Notification notification) {
        String sqlStatement = "INSERT INTO Notifications (title, content) VALUES (?, ?)";
        try {
            st = connection.prepareStatement(sqlStatement);
            st.setString(1, notification.getTitle());
            st.setString(2, notification.getContent());

            st.executeUpdate();
            return true;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "An error occurred while add new Notification!", e);
            return false;
        }
    }

    public boolean removeNotification(int notification_id) {
        String sqlStatement = "DELETE FROM Notifications WHERE notification_id = ?";
        try {
            st = connection.prepareStatement(sqlStatement);
            st.setInt(1, notification_id);
            st.executeUpdate();
            return true;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "An error occurred while remove Notification!", e);
            return false;
        }
    }

//    public Notification getNotificationById(int notification_id) {
//        String sqlStatement = "SELECT * FROM Notifications WHERE notification_id = ?";
//
//        try{
//            st = connection.prepareStatement(sqlStatement);
//            st.setInt(1, notification_id);
//            rs = st.executeQuery();
//            if(rs.next()) {
//                return new Notification(
//                        rs.getInt("notification_id"),
//                        rs.getString("title"),
//                        rs.getString("content"),
//                        rs.getTimestamp("created_at")
//                );
//            }
//        }catch (SQLException e) {
//            logger.log(Level.SEVERE, "Database error occurred", e);
//        }
//        return null;
//    }
}
