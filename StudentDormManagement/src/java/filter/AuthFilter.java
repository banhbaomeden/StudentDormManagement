package filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

import java.io.IOException;

// 💡 1. CHỈ ĐỊNH DẤU /* -> Bắt trọn toàn bộ mọi Request gửi đến Server!
@WebFilter(filterName = "AuthFilter", urlPatterns = {"/*"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String uri = req.getRequestURI().toLowerCase();

        // 🛡️ 2. VÙNG AN TOÀN (Danh sách trắng)
        // Những đường link này được phép đi qua mà KHÔNG CẦN đăng nhập
        boolean isLoginRequest = uri.endsWith("login.jsp")
                || uri.contains("/login");


        boolean isStaticResource = uri.contains(".css") || uri.contains(".js") || uri.contains(".png") || uri.contains(".jpg");

        if (isLoginRequest || isStaticResource) {
            chain.doFilter(request, response);
            return; // Đã thả cho đi thì ngắt luồng luôn
        }

        // 🛡️ 3. VÙNG KIỂM SOÁT TẤT CẢ CÁC TRANG CÒN LẠI
        // 🛡️ 3. VÙNG KIỂM SOÁT QUYỀN TRUY CẬP
        HttpSession session = req.getSession(false);
        boolean isLoggedIn = (session != null && session.getAttribute("account") != null);

        if (!isLoggedIn) {
            // Không có thẻ -> Đuổi cổ về Login
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // Đã đăng nhập -> Rút thẻ ra xem là Owner hay Student
        User currentUser = (User) session.getAttribute("account");

        // 💡 Chú ý: Thay getRole() == 1 bằng điều kiện đúng với code của nhóm em!
        boolean isOwner = "OWNER".equalsIgnoreCase(currentUser.getRole());

        // Danh sách các trang CẤM SINH VIÊN bén mảng tới
        boolean isOwnerOnlyPage =
                uri.contains("/notificationcreate") ||
                        uri.contains("/notificationremove") ||
                        uri.contains("/studentedit") ||
                        uri.contains("/studentremove") ||
                        uri.contains("/studentbillcreate") ||
                        uri.contains("/studentbilldelete") ||
                        uri.contains("/studentbilledit") ||
                        uri.contains("/studentbillpay");

        // Nếu trang này chỉ dành cho Owner MÀ người này lại là Student -> Đá về Dashboard
        if (isOwnerOnlyPage && !isOwner) {
            res.sendRedirect(req.getContextPath() + "/dashboard.jsp?error=accessdenied");
            return;
        }

        // 🛡️ BẮT ĐẦU ÉP TRANG CHO SINH VIÊN CHƯA CÓ PROFILE
        if (!isOwner) {
            Boolean hasProfile = (Boolean) session.getAttribute("hasProfile");

            if (hasProfile == null) {
                dal.StudentDAO studentDAO = new dal.StudentDAO();
                // Ép kiểm tra chuẩn xác theo đúng ID tài khoản đang login
                hasProfile = (studentDAO.getStudentByUserId(currentUser.getUserId()) != null);
                session.setAttribute("hasProfile", hasProfile);
            }

            // Kiểm tra trang hiện tại
            boolean isProfilePage = uri.contains("/studentadd");
            boolean isLogoutPage = uri.contains("/logoutservlet");

            // NẾU CHƯA CÓ PROFILE
            if (!hasProfile) {
                // Nếu đang cố tình vào bất kỳ trang nào khác ngoài trang nhập Profile và Đăng xuất
                if (!isProfilePage && !isLogoutPage) {
                    // Ép văng về trang nhập form và mang theo cờ báo lỗi noprofile
                    res.sendRedirect(req.getContextPath() + "/studentAdd?error=noprofile");
                    return;
                }
            }
        }


        // Hợp lệ toàn bộ -> Mở cổng
        chain.doFilter(request, response);
    }
}