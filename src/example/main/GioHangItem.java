package example.main;

public class GioHangItem {
	private SanPham sanPham;
	private int soLuong;
	
	public GioHangItem(SanPham sanPham, int soLuong) {
		super();
		this.sanPham = sanPham;
		this.soLuong = soLuong;
	}
	
	public double thanhTien() {
		return sanPham.getGia()*soLuong;
	}
	
}
