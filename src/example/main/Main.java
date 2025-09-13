package example.main;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<String> danhMucList = new ArrayList();
		ArrayList<MaGiamGia> maGiamGiaList = new ArrayList();
		SanPhamManagement danhSachSanPham = new SanPhamManagement();
		GioHang gioHang = new GioHang();
		danhMucList.add("Tivi");
		danhMucList.add("Tu Lanh");
		danhMucList.add("May Lạnh");
		
		
		SanPham sanPham1 = new SanPham(1,"Tivi Sony", 120, danhMucList.get(0));
		SanPham sanPham2 = new SanPham(2,"May Lanh Kool", 200, danhMucList.get(2));
		SanPham sanPham3 = new SanPham(3,"Tu lanh Toshiba", 100, danhMucList.get(1));
		SanPham sanPham4 = new SanPham(4,"Tu lanh panasonic", 110, danhMucList.get(1));
		
		danhSachSanPham.themSanPham(sanPham1);
		danhSachSanPham.themSanPham(sanPham2);
		danhSachSanPham.themSanPham(sanPham3);
		danhSachSanPham.themSanPham(sanPham4);
		
		System.out.println("Danh sách sản phẩm: ");
		danhSachSanPham.hienThi();
		while (true) {
			int feature = -1;
			System.out.println("Chọn chức năng cần sử dụng: ");
			System.out.println("1. Cập nhật thông tin sản phẩm \n"
					+ "2. Hiển thị danh sách sản phẩm theo giá hoặc danh mục sp \n"
					+ "3. Tính tổng giá trị hàng tồn kho cho từng danh mục sp \n"
					+ "4. Tạo giảm giá \n"
					+ "5. Đặt hàng \n");
			feature = Integer.parseInt(sc.nextLine());
			if (feature == 1) {
				System.out.println("Nhập sản phẩm muốn sửa: ");
				int pos = Integer.parseInt(sc.nextLine());
				System.out.println("Nhập tên mới cho sản phẩm: ");
				String ten = sc.nextLine();
				System.out.println("Nhập giá mới cho sản phẩm: ");
				double gia = Double.parseDouble(sc.nextLine());
				danhSachSanPham.doiTenSanPham(pos, ten);
				danhSachSanPham.doiGiaSanPham(pos, gia);
				danhSachSanPham.hienThi();
			}
			else if (feature == 2) {
				System.out.println("1. Theo giá \n"
						+ "2. Theo danh mục\n"
						+ "Nhập lựa chọn: ");
				int choice = Integer.parseInt(sc.nextLine());
				if (choice == 1) {
					danhSachSanPham.sapXepGiaTang();
					danhSachSanPham.hienThi();
				}
				else if (choice == 2) {
					danhSachSanPham.sapXepDanhMuc();
					danhSachSanPham.hienThi();
				}
			}
			else if (feature ==3) {
				int i = 0;
				for (String danhMuc: danhMucList) {
					System.out.println(i + " " + danhMuc);
					i++;
				}
				System.out.println("Nhập lựa chọn: ");
				String danhMuc = danhMucList.get(Integer.parseInt(sc.nextLine()));
				System.out.println("Tổng giá trị hàng tồn của " + danhMuc
						+ "là: " + danhSachSanPham.tinhGiaTriTon(danhMuc));
			}
			else if (feature == 4) {
				System.out.println("Nhập % giảm giá: ");
				int discount = Integer.parseInt(sc.nextLine());
				System.out.println("Nhập code cho mã giảm giá: ");
				String discountCode = sc.nextLine();
				maGiamGiaList.add(new MaGiamGia(discountCode, discount));
				System.out.println("THÊM MÃ GIẢM GIÁ THÀNH CÔNG!!!!");
			}
			else if (feature == 5) {
				int thanhToan = 0;
				while(thanhToan != 1) {
					System.out.println("Chọn hàng: ");
					SanPham sanPham = danhSachSanPham.get(Integer.parseInt(sc.nextLine()));
					System.out.println("Chọn số lượng: ");
					int soLuong = Integer.parseInt(sc.nextLine());
					gioHang.themVaoGio(new GioHangItem(sanPham,soLuong));
					System.out.println("Nếu muốn thanh toán nhập vào số 1, "
							+ "muốn tiếp tục nhập vào số khác");
					thanhToan = Integer.parseInt(sc.nextLine());
				}
				System.out.println("Hãy nhập vào code giảm giá, nếu không có nhập 0");
				String discountCode = sc.nextLine();
				for(MaGiamGia maGiamGia: maGiamGiaList) {
					if (discountCode.compareTo(maGiamGia.getDiscountCode())==0) gioHang.setMaGiamGia(maGiamGia);
				}
				System.out.println("Tổng tiền phải thanh toán là: " + gioHang.tinhTongTien());
				gioHang.setMaGiamGia(null);
				gioHang.setGioHang(null);
			}
			
		}
	}

}
