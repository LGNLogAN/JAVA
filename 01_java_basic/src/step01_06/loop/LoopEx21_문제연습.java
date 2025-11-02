package step01_06.loop;

import java.util.Random;
import java.util.Scanner;

/*
 * # 구구단 게임[3단계]
 * 
 * 1. 구구단 게임을 5회 반복한다.
 * 2. 정답을 맞추면 20점이다.
 * 3. 게임 종료 후, 성적을 출력한다.
 * 
 */

public class LoopEx21_문제연습 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Random ran = new Random();
		int totalScore = 0;
		int answer = 0;
		System.out.println("구구단 게임");
		
		
		for(int i=1; i<=5; i++) {
			
			int mulFirstNumber = ran.nextInt(9)+1; // 0 ~ 8 + 1
			int mulSecondNumber = ran.nextInt(8)+2; // 0 ~ 7 + 2
			
			System.out.print(mulFirstNumber+" X "+mulSecondNumber +" = ");
			answer = scan.nextInt();
			
			if(mulFirstNumber*mulSecondNumber == answer) {
				totalScore += 20;
				
			}
			
			
		}
		System.out.println("점수는 : " + totalScore + "점");
		
		scan.close();
		
	}

}
