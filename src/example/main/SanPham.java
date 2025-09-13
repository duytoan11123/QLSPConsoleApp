package example.main;

public class SanPham {
	private int idSanPham;
	private String tenSanPham;
	private double gia;
	private String danhMuc;
	private int hangTon;
	
	public SanPham(int idSanPham, String tenSanPham, double gia, String danhMuc) {
		super();
		this.idSanPham = idSanPham;
		this.tenSanPham = tenSanPham;
		this.gia = gia;
		this.danhMuc = danhMuc;
		this.hangTon = 15;
	}
	public int getIdSanPham() {
		return idSanPham;
	}
	public void setIdSanPham(int idSanPham) {
		this.idSanPham = idSanPham;
	}
	public String getTenSanPham() {
		return tenSanPham;
	}
	public void setTenSanPham(String tenSanPham) {
		this.tenSanPham = tenSanPham;
	}
	public double getGia() {
		return gia;
	}
	public void setGia(double gia) {
		this.gia = gia;
	}
	public String getDanhMuc() {
		return danhMuc;
	}
	public void setDanhMuc(String danhMuc) {
		this.danhMuc = danhMuc;
	}
	
	public double tinhGiaTriTon() {
		return gia * hangTon;
	}
	
}
