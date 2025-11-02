package step06_02.method;

import java.text.SimpleDateFormat;
import java.util.Scanner;

// 생성자를 이용한 필드 초기화



// DTO ( Data Transfer Object ) : 데이터 전송 모델(형식,틀,모양,양식) 객체
class GoodsDTO {
	
	String goodsCd;
	String goodsNm;
	int goodsPrice;
	
	void setData(String goodsCd , String goodsNm , int goodsPrice) {
		this.goodsCd = goodsCd;
		this.goodsNm = goodsNm;
		this.goodsPrice = goodsPrice;
	}

	// 생성자 단축키 > 좌측 상단 Source > Generate Constructor Using Fields..
	GoodsDTO(String goodsCd, String goodsNm, int goodsPrice) {
		// 파라메타로 전달된 데이터를 필드에 저장.
		this.goodsCd = goodsCd;
		this.goodsNm = goodsNm;
		this.goodsPrice = goodsPrice;
	}
	
	void printData() {
		System.out.println("goodsCd : " + this.goodsCd);
		System.out.println("goodsNm : " + this.goodsNm);
		System.out.println("goodsPrice : " + this.goodsPrice);
	}
	
}



public class MethodEx19_02 {

	public static void main(String[] args) {

		// (before)
		/*
		GoodsDTO before1 = new GoodsDTO();
		before1.goodsCd = "0x001";
		before1.goodsNm = "맨투맨";
		before1.goodsPrice = 40000;
		
		GoodsDTO before2 = new GoodsDTO();
		before2.setData("0x001" , "맨투맨" , 40000);
		*/
		
		// (after) 생성자를 이용한 멤버변수 초기화
		GoodsDTO object = new GoodsDTO("0x001" , "맨투맨" , 40000);
		object.printData();
		
		GoodsDTO object2 = new GoodsDTO("0x002","청바지",50000);
		object2.printData();
		// 생성자 사용예시
		Scanner scan = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		scan.close();
		
	}

}
