package step07_01.objectArray;

import java.util.ArrayList;

/*

	 # foreach
	 
	 [ 구조 ]
	 
	 for (element type 변수명 : 반복가능한 자료형) {
	 	명령어;
	 }
	
	 - 반복횟수 제어가 없다.
	 
	 - 반복 자료형의 크기만큼 처음부터 끝까지 반복하면서 반복 자료형의 element가 직접 변수에 저장되고 
	   for문의 몸체{}를 반복하여 실행한다.

*/
class ang {
	int n1 = 20;
	String s1 = "hi";
}
public class ObjectArrayEx11 {

	public static void main(String[] args) {
		
		// 사용 예시 1)
		int[] arr1 = {10 , 20 , 30 , 40 , 50 , 60 , 70 , 80 , 90 , 100};
		
		// 기본 for
		for (int i = 0; i < arr1.length; i++) {
			System.out.print(arr1[i] + " ");
		}
		System.out.println();
		
		// for each
		for (int i : arr1) {
			System.out.print(i + " ");
		}
		System.out.println("\n\n");		
		// 사용 예시 2)
		
		// 기본 for
		String[] arr2 = {"한놈" , "두시기" , "석삼" , "너구리" , "오징어"};
		for (int i = 0; i < arr2.length; i++) {
			System.out.print(arr2[i] + " ");
			
		}
		System.out.println();
		// for each
		for (String koreanIdx : arr2) {
			System.out.print(koreanIdx + " ");
		}
		System.out.println("\n\n");
		
		
		// 사용 예시 3)
		ArrayList<Product> productList = new ArrayList<Product>();
		productList.add(new Product());
		System.out.println(productList.get(0).name);
		
		
		
		for (int i = 1; i < 11; i++) {
			Product temp = new Product();
			temp.name = "상품" + i;
			temp.price = 10000 * i;
			
			productList.add(temp);			
		}
		
		
		// 기존 for 
		for (int i = 0; i < productList.size(); i++) {
			//System.out.println(productList.get(i));
			System.out.println(productList.get(i).name);
			System.out.println(productList.get(i).price);
		}
		System.out.println("\n\n");
		
		// for each
		
		for (Product product : productList) {
			System.out.println(product.name);
		}
	}

}
