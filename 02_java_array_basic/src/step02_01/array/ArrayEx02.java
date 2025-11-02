package step02_01.array;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayEx02 {
	public static void main(String[] args) {
		String[] test1 = null;
		test1          = new String[3];
		
		double  [] test2 = new double  [5];
		char    [] test3 = new char    [1];
		boolean [] test4 = new boolean [10];
		
		// 배열 사용예시 2 : 축약형 ( 배열을 처음생성할때만 가능 )
		int[] arr1 = new int[3];
		
		arr1[0] = 10;
		arr1[1] = 20;
		arr1 = new int[10]; // 100개의 배열을  새로 생성 ( 원래있던것들은 사라짐 )
		int   [] arr2  = {   10, 20, 30, 40, 50, 60, 70, 80, 90, 100    };
		String[] arr3  = { "한놈", "두식이", "석삼", "너구리", "오징어" };
		char[] arr4 = {'O','X','X','O','X' };
		
		int[] arr5 = new int[10];
		for (int i = 0; i < arr5.length; i++) {
			arr5[i] = i+1;
		}
		// 배열의 요소를 출력
		for (int i = 0; i < arr1.length; i++) {
			System.out.println(arr1[i] + " ");
		}
		System.out.println();
		// Arrays.toString(배열명) : 배열의 전체요소 간편 출력 
		System.out.println(Arrays.toString(arr3)); // import java.util.Arrays;
		System.out.println(Arrays.toString(arr4));
		System.out.println(Arrays.toString(arr5));
		// 배열 사용예시 3 :
		
	}
}
