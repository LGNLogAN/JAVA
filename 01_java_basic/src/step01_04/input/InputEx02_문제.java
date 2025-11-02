package step01_04.input;

import java.util.Scanner;

public class InputEx02_문제 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
	
		// 문제1) 숫자 2개를 입력받아서 합 출력
		System.out.print("첫 번째 숫자를 입력해주세요 > ");
		int firstNumber = s.nextInt();
		System.out.print("두 번째 숫자를 입력해주세요 > ");
		int secondNumber = s.nextInt();
		System.out.print("합 : " + (firstNumber+secondNumber) + "\n");
		
		// 문제2) 숫자 1개를 입력받아서 홀수이면 true 출력
		System.out.print("숫자를 입력해주세요 > ");
		int getNumber = s.nextInt();
		System.out.println(getNumber%2==1);
		System.out.println();
		
		// 문제3) 성적을 입력받아 60점 이상이고 100점 이하이면 true 출력
		System.out.print("성적을 입력해주세요 > ");
		int getScore = s.nextInt();
		
		System.out.println(getScore <= 60 && getScore >= 100);
		
	}
	
}
