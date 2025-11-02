package step01_05.condition;

import java.util.Scanner;

/*
 * # 영수증 출력[1단계]
 * 
 * 1. 메뉴판을 출력한다.
 * 2. 사용자는 주문하고자 하는 메뉴의 번호를 입력한다.
 * 3. 현금을 입력받는다.
 * 4. 입력받은 현금과 메뉴가격을 확인해, 영수증을 출력한다.
 * 5. 단, 현금이 부족한 경우 "현금이 부족합니다."라는 메세지를 출력한다.
 */


public class IfEx11_문제연습 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int total = 0;
		int price1 = 8700;
		int price2 = 6200;
		int price3 = 1500;
		
		System.out.println("=== 롯데리아 ===");
		System.out.println("1.불고기 버거 : " + price1 + "원");
		System.out.println("2.새우    버거 : " + price2 + "원");
		System.out.println("3.콜         라 : " + price3 + "원");
		
		System.out.println("원하시는 음식의 번호를 입력해주세요");
		int menuChoice = scan.nextInt();
		
		System.out.println("지폐를 입력해주세요");
		int money = scan.nextInt();
		
		
		if(menuChoice==1) {
			if(price1 <= money) {
				total = money-price1;
				System.out.println("결제완료.\n"+"내신 금액 "+money+"원 계산 후 남은 금액 : " + total +"원");
			}
			if(price1 > money) {
				System.out.println("현금이 부족합니다");
			}
		}
		


	}

}
