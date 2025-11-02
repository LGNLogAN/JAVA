package step04_01.string;

import java.util.Scanner;

import javax.print.attribute.Size2DSyntax;

/*
 * # 끝말잇기 게임
 * 
 * 제시어 : 자전거
 * 입력 : 거미
 * 제시어 : 거미
 * 입력 : 미술
 * 제시어 : 미술
 * 입력 : quit
 * 
 * - 종료 -
 * 
 */

public class StringEx10_문제연습 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String start = "자전거";
		System.out.println("제시어 : " + start);
		
		while(true) {
			
			System.out.print("입력 : ");
			String input = scan.nextLine();

			
			if(start.charAt(start.length()-1) == input.charAt(0)) {
				start = input;
				System.out.println("제시어 : " + start);
			}else {
				System.out.println("제시어 : " + start);				
			}
			
			if(start.equals("quit")) {
				System.out.println(" - 종 료 - ");
				break;
			}
			
			
		}

	}

}
