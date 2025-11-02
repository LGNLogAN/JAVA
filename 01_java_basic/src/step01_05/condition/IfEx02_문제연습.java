package step01_05.condition;

import java.util.Scanner;

/*
 * # Up & Down 게임[1단계]
 * 
 * 1. com은 8이다.
 * 2. me는 com의 숫자를 맞추는 게임이다.
 * 3. Scanner로 숫자를 입력받아 me 변수에 저장한다음 아래와 같은 기능을 구현한다.
 * 1) me가 com보다 작으면  Up! 출력 
 * 2) me와 com이 같으면 Bingo! 출력
 * 3) me가 com보다 크면 Down! 출력
 */


public class IfEx02_문제연습 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		System.out.print("[ Up & Down 게임 ] \n숫자를 입력해주세요 ! : ");
		int getUpDownNumber = s.nextInt();
		
		if (getUpDownNumber>8) {
			System.out.println("Down !");
		}
		if (getUpDownNumber<8) {
			System.out.println("Up !");
		}
		if (getUpDownNumber==8) {
			System.out.println("Bingo !");
		}
		
		int com = 8;
		
		s.close();
	}

}
