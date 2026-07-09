package dal;

import model.Utility;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UtilityDAO extends DBContext {
    private static final Logger logger = Logger.getLogger(UtilityDAO.class.getName());

    public Utility getLatestUtility(int roomId) {
        Utility utility = null;

        String sqlStatement = " SELECT TOP 1 electric_new, water_new FROM Utilities WHERE room_id = ? ORDER BY year DESC, month DESC";

        try {
            PreparedStatement ps = connection.prepareStatement(sqlStatement);
            ps.setInt(1, roomId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                utility = new Utility();
                utility.setElectricNew(rs.getInt("electric_new"));
                utility.setWaterNew(rs.getInt("water_new"));
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return utility;
    }

    public Utility getUtilityByRoomAndDate(int roomId, int month, int year) {
        String sql = "SELECT * FROM Utilities WHERE room_id = ? AND month = ? AND year = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, roomId);
            ps.setInt(2, month);
            ps.setInt(3, year);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Utility(
                        rs.getInt("utility_id"),
                        rs.getInt("room_id"),
                        rs.getInt("month"),
                        rs.getInt("year"),
                        rs.getInt("electric_old"),
                        rs.getInt("electric_new"),
                        rs.getInt("water_old"),
                        rs.getInt("water_new"),
                        rs.getDouble("electric_price"),
                        rs.getDouble("water_price")
                );
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return null;
    }

    public boolean updateUtilityIndexes(int roomId, int month, int year, int electricNew, int waterNew) {
        String sql = "UPDATE Utilities SET electric_new = ?, water_new = ? WHERE room_id = ? AND month = ? AND year = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, electricNew);
            ps.setInt(2, waterNew);
            ps.setInt(3, roomId);
            ps.setInt(4, month);
            ps.setInt(5, year);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Database error occurred", e);
        }
        return false;
    }
}
