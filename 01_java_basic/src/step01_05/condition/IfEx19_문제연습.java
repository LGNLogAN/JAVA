package step01_05.condition;

import java.util.Random;
import java.util.Scanner;

/*
 * # ATM[1단계] : 이체하기
 * 
 * 1. 이체할 계좌번호를 입력받는다.
 * 2. 계좌번호가 일치하면,
 * 3. 이체할 금액을 입력받는다.
 * 4. 이체할 금액 <= myMoney	: 이체가능
 * 			myMoney   - 이체할 금액
 * 			yourMoney + 이체할 금액
 *    이체할 금액  > myMoney 	: 이체불가
 */

public class IfEx19_문제연습 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Random ran = new Random();
		
		
		int myMoney = 8700;
		int yourAcc = 4321;
		int yourMoney = 12000;
		
		System.out.println("ATM[1단계] 이체");
		System.out.println("이체할 계좌번호를 입력하시오");
		int authAcc = scan.nextInt();
		System.out.println("이체하실 금액을 입력해주세요");
		int sendMoney = scan.nextInt();
		
		
		
		if(yourAcc==authAcc) {
			if(myMoney>=sendMoney) {
				yourMoney+=sendMoney;
				myMoney-=sendMoney;
			}else if(myMoney<sendMoney) {
				System.out.println("이체 불가");
			}
		}else {
			System.out.println("안돼");
		}
		System.out.println("myMoney = " + myMoney + "원");
		System.out.println("yourMoney = " + yourMoney + "원");
	
	}

}
