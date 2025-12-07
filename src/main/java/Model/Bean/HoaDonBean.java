package Model.Bean;

import java.util.Date;

public class HoaDonBean {
	private long maHoaDon;
	private Date ngayMua;
	private boolean trangThai;
	private long tongTien;
	public HoaDonBean(long maHoaDon, Date ngayMua, boolean trangThai, long tongTien) {
		super();
		this.maHoaDon = maHoaDon;
		this.ngayMua = ngayMua;
		this.trangThai = trangThai;
		this.tongTien = tongTien;
	}
	public HoaDonBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public long getMaHoaDon() {
		return maHoaDon;
	}
	public void setMaHoaDon(long maHoaDon) {
		this.maHoaDon = maHoaDon;
	}
	public Date getNgayMua() {
		return ngayMua;
	}
	public void setNgayMua(Date ngayMua) {
		this.ngayMua = ngayMua;
	}
	public boolean isTrangThai() {
		return trangThai;
	}
	public void setTrangThai(boolean trangThai) {
		this.trangThai = trangThai;
	}
	public long getTongTien() {
		return tongTien;
	}
	public void setTongTien(long tongTien) {
		this.tongTien = tongTien;
	}
	
	
}
