package example.main;
import java.util.ArrayList;
public class SanPhamManagement {
	private ArrayList<SanPham> sanPhamList = new ArrayList<>();

	public ArrayList<SanPham> getSanPhamList() {
		return sanPhamList;
	}

	public void setSanPhamList(ArrayList<SanPham> sanPhamList) {
		this.sanPhamList = sanPhamList;
	}
	
	public void themSanPham(SanPham sanPham) {
		sanPhamList.add(sanPham);
	}
	public void sapXepGiaTang() {
		sanPhamList.sort((sp1,sp2)->Double.compare(sp1.getGia(), sp2.getGia()));
	}
	
	public void sapXepGiaGiam() {
		sanPhamList.sort((sp1,sp2)->Double.compare(sp2.getGia(), sp1.getGia()));
	}
	
	public void sapXepDanhMuc() {
		sanPhamList.sort((sp1,sp2)->sp1.getDanhMuc().compareTo(sp2.getDanhMuc()));
	}
	
	public void doiTenSanPham(int pos, String ten) {
		sanPhamList.get(pos).setTenSanPham(ten);
	}
	
	public void doiGiaSanPham(int pos, double gia) {
		sanPhamList.get(pos).setGia(gia);
	}
	
	public void hienThi() {
		int i = 0;
		System.out.println("***************************************");
		while (i < sanPhamList.size()) {
			SanPham sanPham = sanPhamList.get(i);
			System.out.println(i+ " " + sanPham.getTenSanPham() + " - "
					+ sanPham.getDanhMuc() + " - " + sanPham.getGia());
			i++;
		}
		System.out.println("***************************************");
	}
	
	public SanPham get(int pos) {
		return sanPhamList.get(pos);
	}
	
	public double tinhGiaTriTon(String danhMuc) {
		double tong = 0;
		for(SanPham sanPham: sanPhamList) {
			if (sanPham.getDanhMuc().compareTo(danhMuc)==0) {
				tong+= sanPham.tinhGiaTriTon();
			}
		}
		return tong;
	}
}
