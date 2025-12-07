package Model.Bean;

public class GioHangBean {
	private String masach;
	private String tensach;
	private long gia;
	private String anh;
	private long thanhtien;
	private long soluong;
	public GioHangBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public GioHangBean(String masach, String tensach, long gia, String anh, long soluong) {
		super();
		this.masach = masach;
		this.tensach = tensach;
		this.gia = gia;
		this.anh = anh;
		this.thanhtien = soluong*gia;
		this.soluong = soluong;
	}
	public String getMasach() {
		return masach;
	}
	public void setMasach(String masach) {
		this.masach = masach;
	}
	public String getTensach() {
		return tensach;
	}
	public void setTensach(String tensach) {
		this.tensach = tensach;
	}
	public long getGia() {
		return gia;
	}
	public void setGia(long gia) {
		this.gia = gia;
	}
	public String getAnh() {
		return anh;
	}
	public void setAnh(String anh) {
		this.anh = anh;
	}
	public long getThanhtien() {
		return soluong*gia;
	}
	public void setThanhtien(long thanhtien) {
		this.thanhtien = thanhtien;
	}
	public long getSoluong() {
		return soluong;
	}
	public void setSoluong(long soluong) {
		this.soluong = soluong;
	}
}
