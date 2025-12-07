package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.BO.HoaDonBO;
import Model.Bean.KhachHangBean;

/**
 * Servlet implementation class HoaDonServelet
 */
@WebServlet("/HoaDonServelet")
public class HoaDonServelet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HoaDonServelet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		HoaDonBO hd = (HoaDonBO) session.getAttribute("hoadon");
		if(hd == null) {
        	hd = new HoaDonBO();
        	session.setAttribute("hoadon", hd);
        }
		
		try {
			KhachHangBean kh =  (KhachHangBean) session.getAttribute("un");
			System.out.println("Tên đăng nhâp" + kh.getTendn());
			System.out.println("Session ID" + session.getId());
			request.setAttribute("dsHoaDon", hd.getDSHoaDon(kh.getTendn()));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		request.getRequestDispatcher("HoaDon.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
