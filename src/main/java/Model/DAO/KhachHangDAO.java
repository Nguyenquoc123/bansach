package Model.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import DungChung.CDungChung;
import Model.Bean.KhachHangBean;

public class KhachHangDAO {
	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(CDungChung.url, CDungChung.un, CDungChung.pass);
	}

	public KhachHangBean KtDangNhap(String un, String password) throws Exception {

		KetNoi();
		String sql = "SELECT * FROM KhachHang WHERE Tendn = ? AND Pass = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, un);
		cmd.setString(2, password);
		ResultSet rs = cmd.executeQuery();

		KhachHangBean kh = null;
		if (rs.next()) {
			long maKhachHang = rs.getLong("makh");
			String hoTen = rs.getString("hoten");
			String diaChi = rs.getString("diachi");
			String soDienThoai = rs.getString("sodt");
			String email = rs.getString("email");
			String tendn = rs.getString("tendn");
			String pass = rs.getString("pass");

			kh = new KhachHangBean(maKhachHang, hoTen, diaChi, soDienThoai, email, tendn, pass);
		}
		rs.close();
		cmd.close();
		return kh;
	}

	public boolean themKhachHang(String hoTen, String diaChi, String soDienThoai, String email, String tenDn, String pass)
			throws Exception {
		KetNoi();
		String sql = "INSERT INTO KhachHang(hoten, diachi, sodt, email, tendn, pass) VALUES(?, ?, ?, ?, ?, ?)";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, hoTen);
		cmd.setString(2, diaChi);
		cmd.setString(3, soDienThoai);
		cmd.setString(4, email);
		cmd.setString(5, tenDn);
		cmd.setString(6, pass);

		long kq = cmd.executeUpdate();

		cmd.close();
		return kq > 0;
	}

}
