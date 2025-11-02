package step01_06.loop;

import java.util.Random;
import java.util.Scanner;

/*
 * # Up & Down 게임[2단계]
 * 
 * 1. 정답을 맞추면 게임은 종료된다.
 * 2. 100점부터 시작해 오답을 입력할 때마다 5점씩 차감된다.
 * 3. 게임 종료 후, 점수를 출력한다.
 * 
 */

public class LoopEx22_문제연습 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Random ran = new Random();
		int score = 100;
		int upDownGameNumber = ran.nextInt(100)+1;
		int answer = 0;
		System.out.println(upDownGameNumber);
		for(int i=1; i<=20; i++) {
			System.out.println("숫자를 입력해주세요 : ");
			answer = scan.nextInt();
			
			if(answer==upDownGameNumber) {
				
				System.out.println("정답입니다 ! ");
				System.out.println("점수 : " + score + "\n");
				break;
				
			}else if(answer>upDownGameNumber) {
				
				System.out.println("다운 !");
				score-=5;
				System.out.println("점수 : " + score + "\n");
				
			}else if(answer<upDownGameNumber) {
				
				System.out.println("업 !");
				score-=5;
				System.out.println("점수 : " + score + "\n");
				
			}
			
			if(score<=0) {
				System.out.println("게임오버");
				System.out.println("정답 : " + upDownGameNumber);
				break;
			}
			
			
		}
		
	}

}
