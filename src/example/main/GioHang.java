package example.main;
import java.util.ArrayList;
public class GioHang {
	private ArrayList<GioHangItem> gioHang = new ArrayList<>();
	private MaGiamGia maGiamGia;
	
	public double tinhTongTien() {
		double tong = 0;
		for (GioHangItem item: gioHang) {
			tong += item.thanhTien();
		}
		if(maGiamGia != null) return tong * (100-maGiamGia.getDiscount())/100;
		return tong;
	}

	public ArrayList<GioHangItem> getGioHang() {
		return gioHang;
	}

	public void setGioHang(ArrayList<GioHangItem> gioHang) {
		this.gioHang = gioHang;
	}

	public MaGiamGia getMaGiamGia() {
		return maGiamGia;
	}

	public void setMaGiamGia(MaGiamGia maGiamGia) {
		this.maGiamGia = maGiamGia;
	}
	
	public void themVaoGio(GioHangItem item) {
		gioHang.add(item);
	}
}
