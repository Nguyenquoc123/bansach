package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Model.BO.GioHangBO;
import Model.BO.HoaDonBO;
import Model.Bean.GioHangBean;
import Model.Bean.KhachHangBean;

@WebServlet("/GioHangServelet")
public class GioHangServelet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        System.out.println("Username" + session.getAttribute("un"));
        if(session.getAttribute("un") == null) {
        	request.getRequestDispatcher("TieuDe.jsp").forward(request, response);
        	
        }
        GioHangBO gh = (GioHangBO) session.getAttribute("giohang");
        HoaDonBO hd = (HoaDonBO) session.getAttribute("hoadon");
        if (gh == null) {
            gh = new GioHangBO();
        }
        if(hd == null) {
        	hd = new HoaDonBO();
        }
        
        String action = request.getParameter("action");
        String masach = request.getParameter("masach");
        String butsua = request.getParameter("butsua");
        String[] dsSelect = request.getParameterValues("select");
        
        String datHang =  request.getParameter("dathang");
        if(datHang != null) {
        	if(gh.getDs().size() <= 0) {
        		session.setAttribute("msgDatHang", "Chưa chọn sản phẩm cần mua!");
        		response.sendRedirect("SachServelet");
        		return;
        	}
        	try {
        		KhachHangBean kh =  (KhachHangBean) session.getAttribute("un");
        		System.out.println("Mã khách hàng " + kh.getMaKhachHang());
				long kq = hd.taoHoaDon(kh.getMaKhachHang());
				System.out.println("Mã hóa đơn " + kq);
				hd.taoChiTietHoaDon(kq, gh.getDs());
				gh.getDs().clear();
				System.out.println("Session ID" + session.getId());
				response.sendRedirect("HoaDonServelet");
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        	return;
        }
        if(butsua != null) {
        	 long soluongMoi = Long.parseLong(request.getParameter(butsua));
             if(soluongMoi >= 1)
             	gh.suaSoLuong(butsua, soluongMoi);
        }
        else if(dsSelect != null) {
        	for(String v : dsSelect) {
        		gh.xoa(v);
        		System.out.println("ma==========: " + v);
        	}
        	System.out.println("danh sachs; " + gh.getDs().size());	
        }
        else if (action != null) {
            switch (action) {
                case "add":
                	System.out.println("add book ===============");
                    String tensach = request.getParameter("tensach");
                    long gia = Long.parseLong(request.getParameter("gia"));
                    String anh = request.getParameter("anh");
                    long soluong = Long.parseLong(request.getParameter("soluong"));

                    gh.them(new GioHangBean(masach, tensach, gia, anh, soluong));
                    break;

                case "remove":
                    gh.xoa(masach);
                    break;

                
            }
        }

        session.setAttribute("giohang", gh);
//        request.setAttribute("giohang", gh);
        request.setAttribute("tongtien", gh.tongTien());

        // Chuyển sang trang giỏ hàng JSP
//        request.getRequestDispatcher("XuLyGioHang.jsp").forward(request, response);
        response.sendRedirect("htGioHang");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
