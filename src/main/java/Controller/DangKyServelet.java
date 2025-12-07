package Controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.BO.KhachHangBO;
@WebServlet("/DangKyServelet")
public class DangKyServelet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String hoTen = request.getParameter("hoten");
        String diaChi = request.getParameter("diachi");
        String soDT = request.getParameter("sodt");
        String email = request.getParameter("email");
        String tendn = request.getParameter("tendn");
        String pass = request.getParameter("pass");
        
        try {
            KhachHangBO khbo = new KhachHangBO();
            boolean kq = khbo.themKhachHang(hoTen, diaChi, soDT, email, tendn, MaHoa.ecrypt(pass));

            if (kq) {
                request.setAttribute("msg", "Đăng ký thành công! Vui lòng đăng nhập.");
                RequestDispatcher rd = request.getRequestDispatcher("TieuDe.jsp");
                rd.forward(request, response);
            } else {
                request.setAttribute("msg", "Tên đăng nhập đã tồn tại!");
                RequestDispatcher rd = request.getRequestDispatcher("dangky.jsp");
                rd.forward(request, response);
            }

            request.getRequestDispatcher("DangKy.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("msg", "Lỗi hệ thống: " + e.getMessage());
            request.getRequestDispatcher("dangky.jsp").forward(request, response);
        }
    }
}

