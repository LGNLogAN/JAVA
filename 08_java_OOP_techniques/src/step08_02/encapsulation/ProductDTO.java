package step08_02.encapsulation;

//DTO : Data Transfer Object  : 데이터 전송 객체 
//VO  : Value Object		  : 값(데이터) 객체
//BO  : Business Object		  : 비즈니스 객체
public class ProductDTO {
	
	private String productId;
	private String productNm;
	private int price;
	private String brandId;
	private String brandNm;
	
	
	
	/*
	    getter & setter 생성 단축키
		좌측 상단 Source > Generate Getters and Getters > selectAll > Generate
	 */
	
	public String getProductId() {
		return productId;
	}
	
	public void setProductId(String productId) {
		this.productId = productId;
	}
	
	public String getProductNm() {
		return productNm;
	}
	
	public void setProductNm(String productNm) {
		this.productNm = productNm;
	}
	
	public int getPrice() {
		return price;
	}
	
	public void setPrice(int price) {
		this.price = price;
	}
	
	public String getBrandId() {
		return brandId;
	}
	
	public void setBrandId(String brandId) {
		this.brandId = brandId;
	}
	
	public String getBrandNm() {
		return brandNm;
	}
	
	public void setBrandNm(String brandNm) {
		this.brandNm = brandNm;
	}
		
	
}