package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.BO.HangBO;
import Model.Bean.KhachHangBean;
import Model.DAO.HangDAO;

/**
 * Servlet implementation class ChiTietHoaDonServelet
 */
@WebServlet("/ChiTietHoaDonServelet")
public class ChiTietHoaDonServelet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ChiTietHoaDonServelet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		HangBO h = (HangBO) session.getAttribute("hangbo");
		
		KhachHangBean kh =  (KhachHangBean) session.getAttribute("un");
		if(kh == null) {
			response.sendRedirect("DangNhapServelet");
			return;
		}
		if(h == null) {
			h = new HangBO();
			session.setAttribute("hangbo", h);
		}
		String mahoadon = request.getParameter("maHoaDon");
		if(mahoadon == null || mahoadon == "") {
			response.sendRedirect("HoaDonServelet");
			return;
		}
		try {
			request.setAttribute("ds", h.getDS(Long.valueOf(mahoadon)));
			request.setAttribute("tongtien", h.getTongTien(h.getDS(Long.valueOf(mahoadon))));
			request.getRequestDispatcher("cthoadon.jsp").forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
