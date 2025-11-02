package step03_01.arrayAdvanced;

import java.util.Arrays;
import java.util.Iterator;

// 2차원 배열

public class ArrayEx36 {

	public static void main(String[] args) {
		
		int[][] arr = new int[2][4];
		System.out.println(Arrays.toString(arr));
		
		arr[0][0] = 10;
		arr[0][1] = 20;
		arr[0][2] = 30;
		arr[0][3] = 40;
		
		arr[1][0] = 50;
		arr[1][1] = 60;
		arr[1][2] = 70;
		arr[1][3] = 80;
		
		System.out.println("arr : " + arr);        // 주소 참조
		System.out.println("arr[0] : " + arr[0]);  // 주소 참조
		System.out.println("arr[1] : " + arr[1]);  // 주소 참조

		System.out.println("arr[0][0] : " + arr[0][0]); // 데이터
		System.out.println("arr[0][1] : " + arr[0][1]); // 데이터
		System.out.println("arr[0][2] : " + arr[0][2]); // 데이터 
		System.out.println("arr[0][3] : " + arr[0][3]); // 데이터
		
		System.out.println("arr[1][0] : " + arr[1][0]); // 데이터
		System.out.println("arr[1][1] : " + arr[1][1]); // 데이터
		System.out.println("arr[1][2] : " + arr[1][2]); // 데이터
		System.out.println("arr[1][3] : " + arr[1][3]); // 데이터
		System.out.println();
		
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
				System.out.println();
			}
		}
		System.out.println();
		
		
		
		// 생각해보기
		// int[][] temp1 = arr;		주소// 주소 or 데이터
		// int[] temp2 = arr[0];    주소
		// int[] temp3 = arr[1]; 	주소
		// int temp4 = arr[0][0]; 데이터
		// int temp5 = arr[1][1]; 데이터
		
		// 2차원 배열 축약형
		int[][] testArr = { { 10, 20, 30, 40, 50 } , { 60, 70, 80 } , { 90, 100 } };
		
		for (int i = 0; i < testArr.length; i++) {
				System.out.println(Arrays.toString(testArr[i]));
				
		}

	}

}
