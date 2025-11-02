package step01_06.loop;

import java.util.Scanner;

/*
 * # 영수증 출력[2단계]
 * 1. 5번 주문을 받는다.
 * 2. 주문이 끝난 후, 돈을 입력받는다.
 * 3. 각 메뉴별 주문수량과 총금액을 출력한다.
 * 
 * 예)
 * 메뉴 선택 : 1
 * 메뉴 선택 : 1
 * 메뉴 선택 : 2
 * 메뉴 선택 : 2
 * 메뉴 선택 : 3
 * 총 금액 = 31300원
 * 현금 입력 : 32000
 * === 롯데리아 영수증 ===
 * 1. 불고기 버거 : 2개
 * 2. 새우    버거 : 2개
 * 3. 콜         라 : 1개
 * 4. 총   금   액 : 31300원
 * 5. 잔         돈 : 700원
 */


public class LoopEx05_문제연습 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int bulgogiBurgerPrice = 8700;
		int shrimpBurgerPrice  = 6200;
		int colaPrice = 1500;
		int bulgogiBurgerCount = 0;
		int shrimpBurgerCount  = 0;
		int colaCount = 0;
		int i = 1;
		int orderCount = 0;
		int money = 0;
		int inp = 0;
		
		System.out.println("=== 롯데리아 ===");
		System.out.println("1.불고기 버거 : " + bulgogiBurgerPrice + "원");
		System.out.println("2.새우    버거 : " + shrimpBurgerPrice + "원");
		System.out.println("3.콜         라 : " + colaPrice + "원");
		
		while ( i <= 5 ) {
			System.out.print("주문하시는 상품의 번호를 입력해주세요 : ");
			orderCount = scan.nextInt();
			
			if(orderCount==1) {
				bulgogiBurgerCount++;
			}else if(orderCount==2) {
				shrimpBurgerCount++;
			}else if(orderCount==3) {
				colaCount++;
			}
			i++;
		}
		
		int total = (bulgogiBurgerCount*bulgogiBurgerPrice)+(shrimpBurgerCount*shrimpBurgerPrice)+(colaCount*colaPrice);
		
		System.out.print("돈을 지불해주세요 : ");
		money = scan.nextInt();
		
		if(money<total) {
			while(inp<2) {
				System.out.println("금액이 부족합니다 다시 입력해주세요");
				money = scan.nextInt();
				if(money>=total) {
					inp=3;
				}
			}
		}
		
		System.out.println("=== 롯데리아 영수증 ===");
		System.out.println("1. 불고기버거 : "+ bulgogiBurgerCount +"개");
		System.out.println("2. 새우버거 : "+ shrimpBurgerCount +"개");
		System.out.println("3. 콜라 : "+ colaCount +"개");
		System.out.println("총 금액 : " + total );
		System.out.println("내신 금액 : " + money);
		System.out.println("잔돈 : " + (money-total));
		
		scan.close();
	}

}
