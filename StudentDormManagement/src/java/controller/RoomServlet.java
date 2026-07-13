package controller;

import dao.RoomDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import model.Room;

@WebServlet(name = "RoomServlet", urlPatterns = {"/rooms"})
@MultipartConfig
public class RoomServlet extends HttpServlet {

    private static final int PAGE_SIZE = 5;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = getAction(request);
        RoomDAO roomDAO = new RoomDAO();

        if ("new".equals(action)) {
            request.getRequestDispatcher("/room-form.jsp").forward(request, response);
            return;
        }

        if ("edit".equals(action)) {
            int roomId = parseInt(request.getParameter("id"), 0);
            request.setAttribute("room", roomDAO.findById(roomId));
            request.getRequestDispatcher("/room-form.jsp").forward(request, response);
            return;
        }

        String keyword = value(request.getParameter("keyword"));
        String status = value(request.getParameter("status"));
        int page = Math.max(parseInt(request.getParameter("page"), 1), 1);
        int totalRows = roomDAO.countRooms(keyword, status);
        int totalPages = Math.max((int) Math.ceil(totalRows * 1.0 / PAGE_SIZE), 1);
        if (page > totalPages) {
            page = totalPages;
        }

        request.setAttribute("rooms", roomDAO.getRooms(keyword, status, page, PAGE_SIZE));
        request.setAttribute("keyword", keyword);
        request.setAttribute("status", status);
        request.setAttribute("page", page);
        request.setAttribute("totalPages", totalPages);
        request.getRequestDispatcher("/rooms.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = getAction(request);
        RoomDAO roomDAO = new RoomDAO();

        if ("delete".equals(action)) {
            roomDAO.delete(parseInt(request.getParameter("id"), 0));
            response.sendRedirect("rooms");
            return;
        }

        if ("upload".equals(action)) {
            int roomId = parseInt(request.getParameter("id"), 0);
            String imagePath = saveImage(request.getPart("image"));
            if (!imagePath.isEmpty()) {
                roomDAO.updateImage(roomId, imagePath);
            }
            response.sendRedirect("rooms");
            return;
        }

        Room room = new Room();
        room.setRoomId(parseInt(request.getParameter("roomId"), 0));
        room.setRoomCode(value(request.getParameter("roomCode")));
        room.setArea(parseDouble(request.getParameter("area"), 0));
        room.setCapacity(parseInt(request.getParameter("capacity"), 0));
        room.setPrice(parseDouble(request.getParameter("price"), 0));
        room.setStatus(value(request.getParameter("status")));
        room.setImagePath(value(request.getParameter("imagePath")));

        if ("update".equals(action)) {
            roomDAO.update(room);
        } else {
            roomDAO.insert(room);
        }
        response.sendRedirect("rooms");
    }

    private String saveImage(Part part) throws IOException {
        if (part == null || part.getSize() == 0) {
            return "";
        }
        String submittedName = new File(part.getSubmittedFileName()).getName();
        String extension = "";
        int dot = submittedName.lastIndexOf('.');
        if (dot >= 0) {
            extension = submittedName.substring(dot);
        }
        String fileName = System.currentTimeMillis() + extension;
        String relativeFolder = "uploads/rooms";
        String uploadPath = getServletContext().getRealPath("/") + File.separator + relativeFolder;
        File folder = new File(uploadPath);
        if (!folder.exists()) {
            folder.mkdirs();
        }
        part.write(uploadPath + File.separator + fileName);
        return relativeFolder + "/" + fileName;
    }

    private String getAction(HttpServletRequest request) {
        String action = request.getParameter("action");
        return action == null ? "list" : action;
    }

    private String value(String input) {
        return input == null ? "" : input.trim();
    }

    private int parseInt(String input, int fallback) {
        try {
            return Integer.parseInt(input);
        } catch (Exception e) {
            return fallback;
        }
    }

    private double parseDouble(String input, double fallback) {
        try {
            return Double.parseDouble(input);
        } catch (Exception e) {
            return fallback;
        }
    }
}
