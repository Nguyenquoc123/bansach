package Model.DAO;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

import DungChung.CDungChung;
import Model.Bean.GioHangBean;
import Model.Bean.HoaDonBean;

public class HoaDonDAO {
	Connection cn;

	public void KetNoi() throws Exception {
//Nạp database driver
		Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//Mở kết nối
		cn = DriverManager.getConnection(CDungChung.url, CDungChung.un, CDungChung.pass);
	}

	public long taohoadon(long makh) throws Exception {
		KetNoi(); // Kết nối DB

		
//		long maHoaDon = System.currentTimeMillis() + new Random().nextInt(999);
		Date ngayMua = new Date();

		String sql = "INSERT INTO hoadon (NgayMua, makh, damua) VALUES ( ?, ?, ?)";
		PreparedStatement cmd = cn.prepareStatement(sql);

		cmd.setDate(1, new java.sql.Date(ngayMua.getTime()));
		cmd.setLong(2, makh);
		cmd.setBoolean(3, false);

		long kq = cmd.executeUpdate();
		
		
	    
	    cmd.close();
	    cn.close();

	    return getMaHoaDon(makh); // Tra ve ma hoa don
	}

	public long getMaHoaDon(long makh) throws Exception{
		KetNoi();
		String sql = "\r\n"
				+ "select MAX(hd.MaHoaDon) as MaHoaDon from hoadon hd join KhachHang kh on hd.makh = kh.makh\r\n"
				+ "where kh.makh = ?\r\n";
		
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setLong(1, makh);
		ResultSet rs = cmd.executeQuery();
		long mahd = -1;
		
		if(rs.next()) {
			mahd = rs.getLong("MaHoaDon");
		}
		
		cmd.close();
		cn.close();
		return mahd;
	}
	
	public String getMaKhachHang(String tendn) throws Exception {

		String sql = "select * from KhachHang where tendn = ?";
		PreparedStatement cmd = cn.prepareStatement(sql);
		cmd.setString(1, tendn);
		ResultSet rs = cmd.executeQuery();
		if (rs.next())
			return rs.getString("makh");
		return null;
	}
	
	public void taoChiTietHoaDon(long maHoaDon, ArrayList<GioHangBean> dsMua) throws Exception{
		KetNoi();
		long mact;
		String sql = "insert into ChiTietHoaDon(MaSach, MaHoaDon, SoLuongMua) values(?, ?, ?)";
		PreparedStatement cmd;
		for(GioHangBean gh : dsMua) {
			
			cmd = cn.prepareStatement(sql);
			
			cmd.setString(1, gh.getMasach());
			cmd.setLong(2, maHoaDon);
			cmd.setLong(3, gh.getSoluong());
			
			cmd.executeUpdate();
		}
		
//		cmd.close();
		cn.close();
	}
	
	public ArrayList<HoaDonBean> getDSHoaDon(String tendn) throws Exception{
		KetNoi();
        ArrayList<HoaDonBean> ds = new ArrayList<>();
        String sql = "select hd.MaHoaDon, hd.NgayMua, hd.damua, sum(ct.SoLuongMua*s.gia) as N'TongTien' from KhachHang kh join hoadon hd on kh.makh = hd.makh join ChiTietHoaDon ct on hd.MaHoaDon = ct.MaHoaDon join sach s on ct.MaSach = s.masach\r\n"
        		+ "where kh.tendn = ?\r\n"
        		+ "group by hd.MaHoaDon, hd.NgayMua, hd.damua";
        PreparedStatement cmd = cn.prepareStatement(sql);
        cmd.setString(1, tendn);
        ResultSet rs = cmd.executeQuery();
        while (rs.next()) {
           long maHoaDon = rs.getLong("MaHoaDon");
           boolean trangThai = rs.getBoolean("damua");
           long tongTien = rs.getLong("TongTien");
           Date ngayMua = rs.getDate("NgayMua");
           
           ds.add(new HoaDonBean(maHoaDon, ngayMua, trangThai, tongTien));
        }

        return ds;
    }
}
