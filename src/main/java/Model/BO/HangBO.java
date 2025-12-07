package Model.BO;

import java.util.ArrayList;

import Model.Bean.HangBean;
import Model.DAO.HangDAO;

public class HangBO {
	HangDAO h = new HangDAO();

	public ArrayList<HangBean> getDS(long maHoaDon) throws Exception {
		return h.getDS(maHoaDon);
	}

	public long getTongTien(ArrayList<HangBean> ds) throws Exception {
		long sum = 0;
		for (HangBean h : ds) {
			sum += h.getThanhtien();
		}
		return sum;
	}
}
