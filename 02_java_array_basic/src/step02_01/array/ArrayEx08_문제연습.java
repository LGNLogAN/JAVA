package step02_01.array;

import java.util.Arrays;
import java.util.Random;

/*
 * # OMR카드
 * 
 * 1. 배열 answer는 시험문제의 정답지이다.
 * 2. 배열 hgd에 1~5 사이의 랜덤 숫자 5개를 저장한다.
 * 3. answer와 hgd 값을 비교해 정오표를 출력한다.
 * 4. 한 문제당 20점이다.
 * 
 * 예)
 * answer  = {1, 3, 4, 2, 5}
 * hgd     = {1, 1, 4, 4, 3}
 * 정오표  = {O, X, O, X, X}
 * 성적    = 40점
 */


public class ArrayEx08_문제연습 {

	public static void main(String[] args) {
		Random ran = new Random();
		
		
		int[] answer = {1, 3, 4, 2, 5};
		int[] hgd = new int[5];
		char[] bingo = new char[5];
		int total = 0;
		for (int i = 0; i < 5; i++) hgd[i] = ran.nextInt(5)+1;
		
		for (int i = 0; i < hgd.length; i++) {
			if(answer[i]==hgd[i]) {
				bingo[i] = 'O';
			}else {
				bingo[i] = 'X';
			}
		}
		
		for (int i = 0; i < bingo.length; i++) {
			if(bingo[i] =='O') {
				total+=20;
			}
		}
		System.out.println("정오표 : "+ Arrays.toString(bingo));
		System.out.println("성적 : " + total +"점");
	}
	
}
