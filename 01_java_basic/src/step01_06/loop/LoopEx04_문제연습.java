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


public class LoopEx04_문제연습 {

	public static void main(String[] args) {
		Random ran = new Random();
		Scanner scan = new Scanner(System.in);
		
		int i = 1;
		int score = 0;
		int answer = 0;
		System.out.println("구구단 게임 [ 3 단계 ]");
		
		while(i<=5) {
			int mulFirstNumber = ran.nextInt(8)+2; //0~7 +2 2~9
			int mulSecondNumber = ran.nextInt(9)+1; // 0~8 +1 1~9
			System.out.println(mulFirstNumber+" x "+mulSecondNumber +" = (  )");
			System.out.print("괄호에 들어갈 숫자를 입력해주세요 ! : ");
			answer = scan.nextInt();
			
			if(mulFirstNumber*mulSecondNumber == answer) {
				score += 20;
			}
			i++;
		}
		System.out.println();
		System.out.println(score + "점 입니다");
		scan.close();
		
	}

}
