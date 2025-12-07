package Controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.BO.DangNhapBO;
import Model.BO.KhachHangBO;
import Model.Bean.KhachHangBean;
import nl.captcha.Captcha;

@WebServlet("/DangNhapServelet")
public class DangNhapServelet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public DangNhapServelet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String un = request.getParameter("txtun");
		String pass = request.getParameter("txtpass");
		HttpSession session = request.getSession();

		DangNhapBO dn = new DangNhapBO();
		KhachHangBO khBO = new KhachHangBO();

		try {

			System.out.println("Com ga" + MaHoa.ecrypt("123"));
			if (un != null && pass != null) {
				Integer count = (Integer) session.getAttribute("count");
				if (count == null) {
					count = 1;
				}

				Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);
				request.setCharacterEncoding("UTF-8");
				String answer = request.getParameter("answer");
				String err = "";

				if (count >= 3 && (answer == null || !captcha.isCorrect(answer))) {
					err = "Capcha không hợp lệ!";
					System.out.println("Err " + count);
				}

				if (err == "") {

					KhachHangBean khachHang = khBO.KtDangNhap(un, MaHoa.ecrypt(pass));

					if (khachHang != null) {
						// ✅ Lưu người dùng đăng nhập vào session
						session.setAttribute("un", khachHang);

						System.out.println("Đăng nhập thành công: " + khachHang.getTendn());
						response.sendRedirect(request.getContextPath() + "/SachServelet");
						return;
					} else {
						session.setAttribute("count", count + 1);
						request.setAttribute("err", "Tài khoản hoặc mật khẩu không đúng");
					}
				} else
					request.setAttribute("err", err);
			}

			RequestDispatcher rd = request.getRequestDispatcher("TieuDe.jsp");
			rd.forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}
