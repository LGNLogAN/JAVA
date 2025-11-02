package step01_05.condition;

import java.util.Scanner;

/*
 * # 가위(0)바위(1)보(2) 게임[1단계]
 * 
 * 1. com은 바위(1)만 낼 수 있다.
 * 2. me는 0~2 사이의 숫자를 입력받는다.
 * 3. com과 me를 비교해,
 * 		1) 비겼다.
 * 		2) 내가 이겼다.
 * 		3) 내가 졌다.			를 출력한다.
 */


public class IfEx03_문제연습 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int com = 1;
		
		System.out.println("[ 가위(0) 바위(1) 보(2) ]\n숫자를 입력해주세요 ! : ");
		int getRSPNumber = s.nextInt();
		
		if(getRSPNumber==com) {
			System.out.println("비겼다.");
		}
		if(getRSPNumber>com) {
			System.out.println("이겼다.");
		}
		if(getRSPNumber<com) {
			System.out.println("졌다.");
		}
		
		s.close();
	}

}
