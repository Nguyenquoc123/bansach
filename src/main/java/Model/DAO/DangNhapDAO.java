package Model.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import DungChung.CDungChung;
import Model.Bean.SachBean;

public class DangNhapDAO {
	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(CDungChung.url, CDungChung.un, CDungChung.pass);
	}

	public boolean KtDangNhap(String un, String pass) throws Exception {

		KetNoi();
		String sql = "SELECT * FROM KhachHang WHERE Tendn = ? AND Pass = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, un);
		cmd.setString(2, pass);
		ResultSet r = cmd.executeQuery();

		boolean kq = r.next();

		r.close();
		cmd.close();
		return kq;
	}

}