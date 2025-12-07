package Model.BO;



import java.util.ArrayList;
import Model.Bean.GioHangBean;

public class GioHangBO {
    private ArrayList<GioHangBean> ds = new ArrayList<>();

    // Thêm hàng vào giỏ
    public ArrayList<GioHangBean> them(GioHangBean s) {
        // Nếu sách đã có trong giỏ thì cộng dồn số lượng
        for (GioHangBean g : ds) {
            if (g.getMasach().equals(s.getMasach())) {
                g.setSoluong(g.getSoluong() + s.getSoluong());
                return ds;
            }
        }
        ds.add(s);
        return ds;
    }

    // Xóa sách theo mã sách
    public ArrayList<GioHangBean> xoa(String masach) {
        ds.removeIf(g -> g.getMasach().equals(masach));
        return ds;
    }

    // Sửa số lượng (set số lượng mới)
    public ArrayList<GioHangBean> suaSoLuong(String masach, long soluongMoi) {
        for (GioHangBean g : ds) {
        	System.out.println("--------------------------------="+masach);
            if (g.getMasach().equals(masach)) {
                g.setSoluong(soluongMoi);
                
                return ds;
            }
        }
        return ds;
    }

    // Tính tổng tiền
    public long tongTien() {
        long tong = 0;
        for (GioHangBean g : ds) {
            tong += g.getThanhtien();
        }
        return tong;
    }

    // Lấy danh sách giỏ hàng
    public ArrayList<GioHangBean> getDs() {
        return ds;
    }
}
