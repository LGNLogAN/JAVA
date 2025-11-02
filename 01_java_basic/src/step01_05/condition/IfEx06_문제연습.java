package step01_05.condition;

import java.util.Scanner;

/*
 * # 구구단 게임[1단계]
 * 
 * 1. 구구단 문제를 출제하기 위해, 숫자 2개를 입력받는다.
 * 2. 입력받은 숫자를 토대로 구구단 문제를 출력한다.
 * 예)	3 x 7 = ?
 * 3. 문제에 해당하는 정답을 입력받는다.
 * 4. 정답을 비교 "정답" 또는 "땡"을 출력한다.
 */


public class IfEx06_문제연습{

	public static void main(String[] args) {
		System.out.print("[ 구구단 게임 ]\n");
		Scanner s = new Scanner(System.in);
		
		System.out.print("첫 번째 수를 입력해주세요 : ");
		int getNumber1 = s.nextInt();
		System.out.print("두 번째 수를 입력해주세요 : ");
		int getNumber2 = s.nextInt();
		
		System.out.println(getNumber1 + " x " + getNumber2 + " = (  )");
		System.out.print("괄호 안에 들어갈 정답은 ? : ");
		int getResultNumber = s.nextInt();
		
		if(getNumber1*getNumber2==getResultNumber) {
			System.out.println("정답 !");
		}
		if(getNumber1*getNumber2!=getResultNumber) {
			System.out.println("땡 !");
		}
		
		s.close();
	}

}
