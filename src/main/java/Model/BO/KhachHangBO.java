package Model.BO;

import Model.Bean.KhachHangBean;
import Model.DAO.KhachHangDAO;

public class KhachHangBO {
	KhachHangDAO kh = new KhachHangDAO();
	
	public KhachHangBean KtDangNhap(String un, String password) throws Exception {
		return kh.KtDangNhap(un, password);
	}
	
	public boolean themKhachHang(String hoTen, String diaChi, String soDienThoai, String email, String tenDn, String pass)
			throws Exception {
		return kh.themKhachHang(hoTen, diaChi, soDienThoai, email, tenDn, pass);
	}
}
