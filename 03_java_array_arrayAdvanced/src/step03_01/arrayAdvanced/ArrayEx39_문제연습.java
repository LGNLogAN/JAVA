package step03_01.arrayAdvanced;

import java.util.Arrays;

/*
 *	# 2차원배열 기본문제[3단계]
*/

public class ArrayEx39_문제연습 {

	public static void main(String[] args) {
		
		int[][] arr = {
			{101, 102, 103, 104},
			{201, 202, 203, 204},
			{301, 302, 303, 304}
		}; 
		
		int[] garo = new int[3];
		int[] sero = new int[4];
		
		// 문제 1) 가로 합 출력
		// 정답 1) 410, 810, 1210
		int garo1 = 0;
		int garo2 = 0;
		int garo3 = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				garo[i] += arr[i][j];
				sero[j] += arr[i][j];
			}
		}
		System.out.println(Arrays.toString(garo));
		System.out.println(Arrays.toString(sero));
		// 문제 2) 세로 합 출력
		// 정답 2) 603, 606, 609, 612
		

	}

}
