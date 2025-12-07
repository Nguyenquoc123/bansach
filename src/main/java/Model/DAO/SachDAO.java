package Model.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import DungChung.CDungChung;
import Model.Bean.SachBean;

public class SachDAO {
	Connection cn;

	public void KetNoi() throws Exception {
		// Nạp database driver
		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		cn = DriverManager.getConnection(CDungChung.url, CDungChung.un, CDungChung.pass);
	}

	public ArrayList<SachBean> getSach() throws Exception {
//Ket Noi
		KetNoi();
		String sql = "select * from sach";
		PreparedStatement cmd = cn.prepareStatement(sql);
		ResultSet r = cmd.executeQuery();
		ArrayList<SachBean> ds = new ArrayList<SachBean>();
		while (r.next()) {// Duyet qua cac sach trong bang Sach(csdl)
			String masach = r.getString("masach");// lay ra masach
			String tensach = r.getString("tensach");
			String tacgia = r.getString("tacgia");
			long gia = r.getLong("gia");
			String anh = r.getString("anh");
			long soluong = r.getInt("soluong");
			String maloai = r.getString("maloai");
			SachBean s = new SachBean(masach, tensach, tacgia, gia, anh, maloai, soluong);// Tao ra lop SachBean
			ds.add(s);// Them Sach vao ds
		}
		r.close();
		return ds;
	}

	public ArrayList<SachBean> phantrang(int page) throws Exception {
		// Ket Noi
		KetNoi();
		String sql = "\r\n"
				+ "SELECT * FROM (\r\n"
				+ "    SELECT *,\r\n"
				+ "        ROW_NUMBER() OVER (ORDER BY MaSach) AS RowNum\r\n"
				+ "    FROM Sach\r\n"
				+ ") AS t\r\n"
				+ "WHERE t.RowNum BETWEEN ((? - 1) * 10 + 1) AND (? * 10);\r\n"
				+ "";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setInt(1, page);
		cmd.setInt(2, page);
		ResultSet r = cmd.executeQuery();
		ArrayList<SachBean> ds = new ArrayList<SachBean>();
		while (r.next()) {// Duyet qua cac sach trong bang Sach(csdl)
			String masach = r.getString("masach");// lay ra masach
			String tensach = r.getString("tensach");
			String tacgia = r.getString("tacgia");
			long gia = r.getLong("gia");
			String anh = r.getString("anh");
			long soluong = r.getInt("soluong");
			String maloai = r.getString("maloai");
			SachBean s = new SachBean(masach, tensach, tacgia, gia, anh, maloai, soluong);// Tao ra lop SachBean
			ds.add(s);// Them Sach vao ds
		}
		r.close();
		return ds;
	}

	public ArrayList<SachBean> TimSachTheoMa(String maloai) throws Exception {
//Ket Noi
		KetNoi();

		String sql = "select * from sach where maloai ='" + maloai + "'";
		PreparedStatement cmd = cn.prepareStatement(sql);

		ResultSet r = cmd.executeQuery();
		ArrayList<SachBean> ds = new ArrayList<SachBean>();
		while (r.next()) {// Duyet qua cac sach trong bang Sach(csdl)
			String masach = r.getString("masach");// lay ra masach
			String tensach = r.getString("tensach");
			String tacgia = r.getString("tacgia");
			long gia = r.getLong("gia");
			long soluong = r.getInt("soluong");
//			String maloai = r.getString("maloai");
			String anh = r.getString("anh");
			SachBean s = new SachBean(masach, tensach, tacgia, gia, anh, maloai, soluong);// Tao ra lop SachBean
			ds.add(s);// Them Sach vao ds
		}
		r.close();
		return ds;
	}

	public ArrayList<SachBean> TimSachTheoTen(String ten) throws Exception {
//Ket Noi
		KetNoi();
		ten = ten.trim().toLowerCase();
		String sql = "select * from sach where masach = N'" + ten + "' or Lower(tensach) like N'%" + ten
				+ "%' or tacgia like N'%" + ten + "%'";
		PreparedStatement cmd = cn.prepareStatement(sql);
		ResultSet r = cmd.executeQuery();
		ArrayList<SachBean> ds = new ArrayList<SachBean>();
		while (r.next()) {// Duyet qua cac sach trong bang Sach(csdl)
			String masach = r.getString("masach");// lay ra masach
			String tensach = r.getString("tensach");
			String tacgia = r.getString("tacgia");
			long gia = r.getLong("gia");
			String anh = r.getString("anh");
			long soluong = r.getInt("soluong");
			String maloai = r.getString("maloai");
			SachBean s = new SachBean(masach, tensach, tacgia, gia, anh, maloai, soluong);// Tao ra lop SachBean
			ds.add(s);// Them Sach vao ds
		}
		r.close();
		return ds;
	}
	
	
}