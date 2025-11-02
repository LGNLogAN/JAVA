package step03_01.arrayAdvanced;

import java.util.Arrays;

// 배열의 주소

public class ArrayEx34 {
	public static void main(String[] args) {
		int nVar1 = 10;
		int nVar2 = nVar1; // 데이터를 대입
		
		nVar1 = 100;
		
		System.out.println(nVar1);
		System.out.println(nVar2);
		
		
		int[] arr = {87, 100, 24, 11, 79};
		int[] temp = arr; // 주소(참조) 대입
		
		System.out.println("arr : " + arr);
		System.out.println("temp : " + temp);
		System.out.println();
		
		System.out.println("arr : " + Arrays.toString(arr));
		System.out.println("temp : " + Arrays.toString(temp));
		System.out.println();
		
		temp[0] = 0;
		arr[1] = 0;
		temp[2] = 0;
		arr[3] = 0;
		temp[4] = 0;
		
		System.out.println("arr : " + Arrays.toString(arr));
		System.out.println("temp : " + Arrays.toString(temp));
		System.out.println();
		
		
	}
}
