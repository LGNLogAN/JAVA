package step06_02.method;

/*

	# 생성자 
	
	 - 생성자도 메서드이기 때문에 메서드 오버로딩 기법이 적용 가능하다.
	 
	 - 생성자 오버로딩을 구현하기 위해서는 메서드와 마찬가지로
	   파라메타의 개수나 타입을 다르게 정의 하면 된다.

*/

class Goods {
	
	String goodsCd;
	String goodsNm;
	int goodsPrice;
	
	// 기본생성자
	Goods(String goodsCd , String goodsNm , int goodsPrice){
		this.goodsCd = goodsCd;
		this.goodsNm = goodsNm;
		this.goodsPrice = goodsPrice;
	}
	
	// 생성자 오버로딩
	Goods (){
		this.goodsCd = "없음";
		this.goodsNm = "없음";
		this.goodsPrice = -1;
	}
	// 생성자 오버로딩
	Goods(String goodsCd , String goodsNm){
		this.goodsCd = goodsCd;
		this.goodsNm = goodsNm;
		this.goodsPrice = -1;
	}
	// 생성자 오버로딩
	Goods(String goodsCd){
		this.goodsCd = goodsCd;
		this.goodsNm = "없음";
		this.goodsPrice = -1;
	}
	
	void printData() {
		System.out.println("goodsCd : " + this.goodsCd);
		System.out.println("goodsNm : " + this.goodsNm);
		System.out.println("goodsPrice : " + this.goodsPrice);
		System.out.println();
	}

	
}


public class MethodEx19_03 {

	public static void main(String[] args) {
		Goods goods1 = new Goods();
		goods1.printData();
		
		Goods goods2 = new Goods("0x001");
		goods2.printData();
		
		Goods goods3 = new Goods("0x002" , "청바지");
		goods3.printData();
		
		Goods goods4 = new Goods("0x003", "바람막이" , 100000);
		goods4.printData();
		
	}

}
