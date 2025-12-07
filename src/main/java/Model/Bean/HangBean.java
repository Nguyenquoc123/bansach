package Model.Bean;

public class HangBean {
	private String mahang;
	private String tenhang;
	private String anh;
	private long gia;
	private long soluong;
	private long thanhtien;

	public String getMahang() {
		return mahang;

	}
	
	

	public String getAnh() {
		return anh;
	}



	public void setAnh(String anh) {
		this.anh = anh;
	}



	public void setMahang(String mahang) {
		this.mahang = mahang;
	}

	public String getTenhang() {
		return tenhang;
	}

	public void setTenhang(String tenhang) {
		this.tenhang = tenhang;
	}

	public long getGia() {
		return gia;
	}

	public void setGia(long gia) {
		this.gia = gia;
	}

	public long getSoluong() {
		return soluong;
	}

	public void setSoluong(long soluong) {
		this.soluong = soluong;
	}

	public long getThanhtien() {
		return thanhtien;
	}

	public void setThanhtien(long thanhtien) {
		this.thanhtien = thanhtien;
	}

	public HangBean(String mahang, String tenhang, long gia, long soluong, String anh) {
		super();
		this.mahang = mahang;
		this.tenhang = tenhang;
		this.gia = gia;
		this.soluong = soluong;
		this.anh = anh;
		this.thanhtien = soluong * gia;
	}

}