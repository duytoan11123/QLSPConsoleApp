package example.main;

public class MaGiamGia {
	private String discountCode;
	private int discount;
	
	public MaGiamGia(String discountCode, int discount) {
		super();
		this.discountCode = discountCode;
		this.discount = discount;
	}
	public String getDiscountCode() {
		return discountCode;
	}
	public void setDiscountCode(String discountCode) {
		this.discountCode = discountCode;
	}
	public int getDiscount() {
		return discount;
	}
	public void setDiscount(int discount) {
		this.discount = discount;
	}
}
