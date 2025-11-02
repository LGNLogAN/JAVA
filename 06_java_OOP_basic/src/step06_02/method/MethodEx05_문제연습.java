package step06_02.method;

import java.util.Scanner;

class Ex05_prac{
	void test1() {
		int sum = 0;
		int[] arr1 = { 1, 2, 3, 4, 5 };
		
		for (int i = 0; i < arr1.length; i++) {
			sum += arr1[i];
		}
		
		System.out.println(sum);
	}
	
	void test2() {
		Scanner scan = new Scanner(System.in);
		int[] arr = new int[3];
		int temp = 0;
		System.out.println("1 번째 정수 입력");
		arr[0] = scan.nextInt();
		System.out.println("2 번째 정수 입력");
		arr[1] = scan.nextInt();
		System.out.println("3 번째 정수 입력");
		arr[2] = scan.nextInt();
		
		for (int i = 0; i < arr.length; i++) {
			if(temp < arr[i]) {
				temp = arr[i];
			}
		}
		
		System.out.println("최대 값 : " + temp);
		
		scan.close();
	}
	
}


public class MethodEx05_문제연습 {

	public static void main(String[] args) {

			Ex05_prac e = new Ex05_prac();
						
			// 문제 1) 1부터 5까지의 합을 출력하는 메서드
			e.test1();
			
			// 문제 2) 정수 3개를 배열에 입력받아 최대값을 출력하는 메서드
			e.test2();
		


	}

}
