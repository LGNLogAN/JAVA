package step06_01.classObject;

/*
 * 
 * # 클래스의 범위
 * 
 * 		- 같은 패키지 안의 클래스는 다른 클래스에서 사용이 가능하다.
 *       ( 구체적인 접근제어자는 객체지향 기법에서 공부 )
 * 
 * */
class Product{
	
	// 클래스의 필드는 초깃값이 지정되어 있다.
	// 
	String code;
	String name;
	String imgNm;
	int deliveryPrice = 3000;
	int price;
}
public class ClassEx02 {

	public static void main(String[] args) {
		
		// 같은 패키지 안의 클래스는 다른 클래스에서 사용이 가능하다.(접근제어자는 후에 자세히 공부)
		
		Member member = new Member();
		member.id = "fhrks";
		
		Product pr = new Product();
		
		pr.code = "0x001";
		pr.name = "스마트 TV";
		pr.imgNm = "스마트TV.PNg";
		pr.price = 1500000;
		pr.deliveryPrice = 0;
		
		System.out.println("pr : " + pr);
		System.out.println("code : " + pr.code);
		System.out.println("name : " + pr.name);
		System.out.println("imgNm : " + pr.imgNm);
		System.out.println("price : " + pr.price);
		System.out.println("deliveryPrice : " + pr.deliveryPrice);
		// 같은 패키지 안의 클래스는 다른 클래스에서 사용이 가능하다.(접근제어자는 후에 자세히 공부)
	}

}
