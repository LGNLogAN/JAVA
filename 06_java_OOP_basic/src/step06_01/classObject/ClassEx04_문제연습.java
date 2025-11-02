package step06_01.classObject;

import java.util.Random;
import java.util.Scanner;

class Ex04_prac4 {

	int[] hakbuns = {1001, 1002, 1003, 1004, 1005};
	int[] scores  = new int[5];
	
}



public class ClassEx04_문제연습 {

	public static void main(String[] args) {
		Ex04_prac4 ex4 = new Ex04_prac4();
		Scanner scan = new Scanner(System.in);
		Random ran = new Random();
		double sum = 0;
		double avg = 0;
		int cnt = 0;
		// 문제1) scores배열에 1~100점 사이의 정수를 5개 저장
		// 예   1) 87, 11, 92, 14, 47
		
		for (int i = 0; i < ex4.scores.length; i++) {
			ex4.scores[i] = ran.nextInt(100)+1;
			System.out.print(ex4.scores[i] + " ");
		}
		System.out.println();
		
		// 문제2) 전교생의 총점과 평균 출력
		// 예   2) 총점(251) 평균(50.2)
		for (int i = 0; i < ex4.scores.length; i++) {
			sum+=ex4.scores[i];
			avg = sum / (double) ex4.scores.length;
		}
		System.out.print("총점 : " + sum + " 평균 : " + avg);
		System.out.println();
		//sum = 0;
		//avg = 0; 
		
		// 문제3) 성적이 60점 이상이면 합격. 합격생 수 출력
		// 예   3) 2명
		for (int i = 0; i < ex4.scores.length; i++) {
			if(ex4.scores[i] >= 60) {
				cnt++;
			}
		}
		System.out.println(cnt + "명");
		
		// 문제4) 인덱스를 입력받아 성적 출력
		// 정답4) 인덱스 입력 : 1	성적 : 11점
		System.out.print("인덱스 입력 : ");
		int idx = scan.nextInt();
		System.out.println("성적 : " + ex4.scores[idx]);

		// 문제5) 성적을 입력받아 인덱스 출력
		// 정답5) 성적 입력 : 11		인덱스 : 1
		System.out.print("성적 입력 : ");
		int idx2 = scan.nextInt();

		for(int i = 0; i < ex4.scores.length; i++) {
			if(ex4.scores[i] == idx2) {
				System.out.println("인덱스 : " + i );
			}
		}
		// 문제6) 학번을 입력받아 성적 출력
		// 정답6) 학번 입력 : 1003	성적 : 45점
		
		System.out.print("학번 입력 : ");
		int idx4 = scan.nextInt();
		for (int i = 0; i < ex4.hakbuns.length; i++) {
			if(ex4.hakbuns[i] == idx4) {
				System.out.print("성적 : " + ex4.scores[i]);
			}
		}
		// 문제7) 학번을 입력받아 성적 출력
		// 		단, 없는학번 입력 시 예외처리
		// 예   7)
		// 학번 입력 : 1002		성적 : 11점
		// 학번 입력 : 1000		해당학번은 존재하지 않습니다.
		
	
		// 문제8) 1등학생의 학번과 성적 출력
		// 정답8) 1004번(98점)
		scan.close();
	}

}
