package step03_01.arrayAdvanced;

import java.util.Iterator;
import java.util.Scanner;

/*
 *	# 2차원배열 기본문제[2단계]
*/

public class ArrayEx38_문제연습 {

	public static void main(String[] args) {
		
		int[][] arr = new int[3][3];
		
		int k = 1;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = 10 * k;
				k += 1;
			}
		}
		
		/*
		 * 10 20 30
		 * 40 50 60
		 * 70 80 90 
		 * */
		
		// 문제 1) 인덱스 2개를 입력받아 값 출력
		// 예    1) 인덱스1 입력 : 1	인덱스2 입력 : 2
		//		   값 출력 : 60 
		Scanner scan = new Scanner(System.in);
		
		System.out.print("인덱스1 입력 : " );
		int idx1 = scan.nextInt();
		System.out.print("인덱스2 입력 : " );
		int idx2 = scan.nextInt();
		
		System.out.println(arr[idx1][idx2]);
		
		// 문제 2) 값을 입력받아 인덱스 2개 출력
		// 예    2) 값 입력 : 60
		//		   인덱스1 출력 : 1	인덱스2 출력 : 2
		System.out.print("값을 입력해주세요 : ");
		int idx = scan.nextInt();
		
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if(arr[i][j]==idx) {
					System.out.println("인덱스1 출력 : " + i +" 인덱스2 출력 : " + j );
					break;
				}
			}
		}
		System.out.println();
		// 문제 3) 가장 큰 값의 인덱스 2개 출력
		// 정답 3) 2 2
		System.out.println("가장 큰 값의 인덱스");
		int inp = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if(inp < arr[i][j]) {
					inp = arr[i][j];
				}
			}
		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if(arr[i][j]==inp) {
					System.out.println("인덱스1 출력 : " + i +" 인덱스2 출력 : " + j );
					break;
				}
			}
		}
		
		// 문제 4) 값 2개를 입력받아 값 교체
		
		System.out.print("값 1 : ");
		int q1 = scan.nextInt();
		System.out.print("값 2 : ");
		int q2 = scan.nextInt();
		
		int w1 = 0;
		int w2 = 0;
		int e1 = 0;
		int e2 = 0;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if(arr[i][j] == q1) {
					w1 = i;
					w2 = j;
				}else if(arr[i][j] == q2) {
					e1 = i;
					e2 = j;
				}
			}
		}
		
		int w3 = arr[w1][w2];
		int e3 = arr[e1][e2];
		
		arr[w1][w2] = e3;
		arr[e1][e2] = w3;
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

		scan.close();

	}

}
