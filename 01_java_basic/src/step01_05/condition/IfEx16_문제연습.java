package step01_05.condition;

import java.util.Random;
import java.util.Scanner;

/*
 * # 홀짝 게임
 * 
 * 1. 1~100사이의 랜덤 숫자를 저장한다.
 * 2. 저장된 랜덤 숫자를 보여주고,
 * 3. 해당 숫자가 홀수인지 짝수인지 맞추는 게임이다.
 * 
 */

public class IfEx16_문제연습 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		Random ran = new Random();
		int rNum1 = ran.nextInt(101)+1;
		System.out.println("랜덤된 숫자 : " + rNum1);
		
		System.out.println("1.홀수");
		System.out.println("2.짝수");

		System.out.print("번호를 선택하세요 : ");
		int choice = scan.nextInt();
		
		if(choice==1) {
			if(rNum1%2==1) {
				System.out.println("정답입니다 "+rNum1+" 은 홀수입니다.");
			}
			if(rNum1%2==0) {
				System.out.println("틀렸습니다 "+rNum1+" 은 짝수입니다.");
			}
		}
		if(choice==2) {
			if(rNum1%2==1) {
				System.out.println("틀렸습니다 "+rNum1+" 은 홀수입니다.");
			}
			if(rNum1%2==0) {
				System.out.println("정답입니다 "+rNum1+" 은 짝수입니다.");
			}
		}
		
		scan.close();

	}

}
