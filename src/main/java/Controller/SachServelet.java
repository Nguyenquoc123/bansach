package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.BO.LoaiBO;
import Model.BO.SachBO;
import Model.Bean.LoaiBean;
import Model.Bean.SachBean;
@WebServlet("/SachServelet")
public class SachServelet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String pn = request.getParameter("page");
		int page = 1;
		if(pn != null) {
			page = Integer.valueOf(pn);
		}
		
		HttpSession session = request.getSession();
		String msg = (String) session.getAttribute("msgDatHang");
		request.setAttribute("msgDatHang", msg);
		if (msg != null) {
		    request.setAttribute("msgDatHang", msg);
		    session.removeAttribute("msgDatHang"); 
		    System.out.println("Chạy ko");
		}
		
		try {
			LoaiBO l = new LoaiBO();
			ArrayList<LoaiBean> dsloai = l.getLoai();
			request.setAttribute("lstLoai", dsloai);// lay all loai
			request.setCharacterEncoding("utf-8");
			String maloai = request.getParameter("ml");
			String ten = request.getParameter("txttk");
			SachBO s = new SachBO();
			if (maloai != null) {// neu tim theo ma
				ArrayList<SachBean> dsma = s.TimSachTheoMa(maloai);
				request.setAttribute("lstma", dsma);

			} else if (ten != null) {// Neu tim theo ten sach hoac tac gia
				ArrayList<SachBean> dstk = s.TimSachTheoTen(ten);
				request.setAttribute("lsttk", dstk);// tra ve sach tim duoc
			} else {// Neu chay lan dau tien
//				ArrayList<SachBean> dssach = s.getSach();
				ArrayList<SachBean> dssach = s.phantrang(page);
				request.setAttribute("lstSach", dssach);
			}
			RequestDispatcher rd = request.getRequestDispatcher("htSach.jsp");
			rd.forward(request, response);
		} catch (Exception tt) {
			response.getWriter().println("<html><body>" + tt.getMessage() + "</body></html>");
		}
	}
}
