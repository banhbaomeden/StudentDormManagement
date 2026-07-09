/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dal.DBContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Room;

public class RoomDAO extends DBContext {

    public int countRooms(String keyword, String status) {
        String sql = "SELECT COUNT(*) FROM Rooms WHERE (? = '' OR room_code LIKE ?) AND (? = '' OR status = ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            String key = keyword == null ? "" : keyword.trim();
            String st = status == null ? "" : status.trim();
            ps.setString(1, key);
            ps.setString(2, "%" + key + "%");
            ps.setString(3, st);
            ps.setString(4, st);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public List<Room> getRooms(String keyword, String status, int page, int pageSize) {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM Rooms "
                + "WHERE (? = '' OR room_code LIKE ?) AND (? = '' OR status = ?) "
                + "ORDER BY room_id OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            String key = keyword == null ? "" : keyword.trim();
            String st = status == null ? "" : status.trim();
            ps.setString(1, key);
            ps.setString(2, "%" + key + "%");
            ps.setString(3, st);
            ps.setString(4, st);
            ps.setInt(5, Math.max(page - 1, 0) * pageSize);
            ps.setInt(6, pageSize);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                rooms.add(mapRoom(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rooms;
    }

    public Room findById(int roomId) {
        String sql = "SELECT * FROM Rooms WHERE room_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRoom(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insert(Room room) {
        String sql = "INSERT INTO Rooms(room_code, area, capacity, price, status, image_path) VALUES(?,?,?,?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            setRoomParams(ps, room);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Room room) {
        String sql = "UPDATE Rooms SET room_code=?, area=?, capacity=?, price=?, status=?, image_path=? WHERE room_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            setRoomParams(ps, room);
            ps.setInt(7, room.getRoomId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateImage(int roomId, String imagePath) {
        String sql = "UPDATE Rooms SET image_path=? WHERE room_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, imagePath);
            ps.setInt(2, roomId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int roomId) {
        String sql = "DELETE FROM Rooms WHERE room_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Room> getAvailableRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM Rooms WHERE status = 'EMPTY' ORDER BY room_code";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                rooms.add(mapRoom(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rooms;
    }

    private void setRoomParams(PreparedStatement ps, Room room) throws Exception {
        ps.setString(1, room.getRoomCode());
        ps.setDouble(2, room.getArea());
        ps.setInt(3, room.getCapacity());
        ps.setDouble(4, room.getPrice());
        ps.setString(5, room.getStatus());
        ps.setString(6, room.getImagePath());
    }

    private Room mapRoom(ResultSet rs) throws Exception {
        Room room = new Room();
        room.setRoomId(rs.getInt("room_id"));
        room.setRoomCode(rs.getString("room_code"));
        room.setArea(rs.getDouble("area"));
        room.setCapacity(rs.getInt("capacity"));
        room.setPrice(rs.getDouble("price"));
        room.setStatus(rs.getString("status"));
        room.setImagePath(rs.getString("image_path"));
        return room;
    }
}
