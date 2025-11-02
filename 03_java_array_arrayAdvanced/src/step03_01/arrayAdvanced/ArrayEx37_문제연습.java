package step03_01.arrayAdvanced;

import java.util.Arrays;
import java.util.Iterator;

/*
 *	# 2차원배열 기본문제[1단계]
*/

public class ArrayEx37_문제연습 {

	public static void main(String[] args) {
		int[][] arr = new int[3][3];
		int total = 0;
		int k = 1;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = 10 * k;
				k++;
			}
		}
		System.out.print("{ ");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if(arr[i][j] < 90) {
					System.out.print(arr[i][j]+", ");
				}else if(arr[i][j] == 90) {
					System.out.print(arr[i][j]);
				}
			}
		}
		System.out.println(" }");
		System.out.println();
		
		// 문제 1) 전체 합 출력
		// 정답 1) 450
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				total += arr[i][j];
			}
		}
		System.out.println(total);
		System.out.println();
		total = 0;
		
		
		// 문제 2) 4의 배수만 출력
		// 정답 2) 20 40 60 80 
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if(arr[i][j]%4==0) {
					System.out.print(arr[i][j] + " ");
				}
			}
		}
		System.out.println();
		System.out.println();
		
		// 문제 3) 4의 배수의 합 출력
		// 정답 3) 200
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if(arr[i][j]%4==0) {
					total += arr[i][j];
				}
			}
		}
		System.out.println(total);
		total = 0;
		System.out.println();
		
		// 문제 4) 4의 배수의 개수 출력
		// 정답 4) 4
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if(arr[i][j]%4==0) {
					total++;
				}
			}
		}
		System.out.println(total);


	}

}
