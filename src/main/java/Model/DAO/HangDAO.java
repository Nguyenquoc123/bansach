package Model.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import DungChung.CDungChung;
import Model.Bean.HangBean;

public class HangDAO {

	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver

		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(CDungChung.url, CDungChung.un, CDungChung.pass);
	}
	
	public ArrayList<HangBean> getDS(long maHoaDon) throws Exception{
		KetNoi();
		String sql = "Select * from HoaDon hd join ChiTietHoaDon ct on hd.mahoadon = ct.mahoadon join sach s on ct.masach = s.masach where hd.mahoadon = ? ";
		ArrayList<HangBean> ds = new ArrayList<>();
				
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setLong(1, maHoaDon);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String mahang = rs.getString("masach");
			String tenhang = rs.getString("tensach");
			String anh = rs.getString("anh");
			long gia = rs.getLong("gia");
			long soluong = rs.getInt("SoLuongMua");
			HangBean h = new HangBean(mahang, tenhang, gia, soluong, anh);
			ds.add(h);
		}
		rs.close();
		cmd.close();
		cn.close();
		return ds;
				
	}

}
