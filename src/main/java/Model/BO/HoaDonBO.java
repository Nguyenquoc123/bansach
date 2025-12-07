package Model.BO;

import java.util.ArrayList;

import Model.Bean.GioHangBean;
import Model.Bean.HoaDonBean;
import Model.DAO.HoaDonDAO;

public class HoaDonBO {
	HoaDonDAO hd = new HoaDonDAO();
	
	public long taoHoaDon(long makh) throws Exception{
		return hd.taohoadon(makh);
	}
	
	public void taoChiTietHoaDon(long maHoaDon, ArrayList<GioHangBean> dsMua) throws Exception{
		hd.taoChiTietHoaDon(maHoaDon, dsMua);
	}
	
	public ArrayList<HoaDonBean> getDSHoaDon(String tendn) throws Exception{
		return hd.getDSHoaDon(tendn);
	}
}
