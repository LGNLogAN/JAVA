package step01_05.condition;

import java.util.Random;
import java.util.Scanner;

/*
 * # 가위바위보 게임
 * 
 *   if - else if , else 등 구문을 활용하여 자율적으로 작성해보자.
 *   
 *   0 : 가위 , 1 : 바위 , 2 : 보
 */

public class IfEx18_문제연습 {

	public static void main(String[] args) {
		Random ran = new Random();
		Scanner scan = new Scanner(System.in);
		
		int com = 0;	// 랜덤으로 저장
		int me = 0;		// 키보드로 입력받아 저장
		com = ran.nextInt(3);
		
		System.out.println("가위바위보 게임\n{ 0 : 가위 , 1 : 바위 , 2 : 보 }");
		me = scan.nextInt();
		
		if(me==0) {
			if(com==0) {
				System.out.println("비겼다!\n컴퓨터가 낸 숫자 : "+com);
			}
			if(com==1) {
				System.out.println("졌다!\n컴퓨터가 낸 숫자 : "+com);
			}
			if(com==2) {
				System.out.println("이겼다\n컴퓨터가 낸 숫자 : "+com);
			}
		}else if(me==1) {
			if(com==0) {
				System.out.println("이겼다\n컴퓨터가 낸 숫자 : "+com);
			}
			if(com==1) {
				System.out.println("비겼다!\n컴퓨터가 낸 숫자 : "+com);
			}
			if(com==2) {
				System.out.println("졌다!\n컴퓨터가 낸 숫자 : "+com);
			}
		}else if(me==2) {
			if(com==0) {
				System.out.println("졌다!\n컴퓨터가 낸 숫자 : "+com);
			}
			if(com==1) {
				System.out.println("이겼다\n컴퓨터가 낸 숫자 : "+com);
			}
			if(com==2) {
				System.out.println("비겼다!\n컴퓨터가 낸 숫자 : "+com);
			}
		}
		scan.close();
		
	}

}
