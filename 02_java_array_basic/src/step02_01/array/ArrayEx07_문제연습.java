package step02_01.array;

import java.util.Iterator;

/*
 * # 학생성적관리 프로그램[4단계] : 1등학생
 */


public class ArrayEx07_문제연습 {

	public static void main(String[] args) {
		
		int[] studentNums = {1001, 1002, 1003, 1004, 1005};
		int[] scores  = {  87,   11,   45,   98,   23};
		int max = 0;
		int number = 0;
		// 문제) 1등학생의 학번과 성적 출력
		for (int i = 0; i < scores.length; i++) { 
			if(max<scores[i]) {
				max=scores[i];
				number = i;
			}
		}
		System.out.println(studentNums[number]+"번"+ max+"점");
		
		// 정답) 1004번(98점)
		
	}
	
}
