package step06_02.method;

import java.util.Iterator;

class Ex07_prac {
	
	void printEvenOrOdd(int x) {
		if( x % 2 == 0) {
			System.out.println("짝수");
		}else {
			System.out.println("홀수");
		}
	}
	void getAvgBetweenValues(int x, int y) {
		double sum = 0;
		double cnt = 0;
		for (int i = x; i <= y; i++) {
			sum+=i;
			cnt++;
		}
		
		System.out.println(sum/cnt);
		
	}

	void printPrimeNums(int primeNumber) {
		for(int i = 2; i < primeNumber; i++) {
			if(i%)
		}
	}
}


public class MethodEx07_문제연습 {

	public static void main(String[] args) {
		
		
		Ex07_prac e = new Ex07_prac();
		
		// 문제 1) num이 홀수인지 짝수인지 출력하는 메서드
		int num = 19;
		e.printEvenOrOdd(num);

		// 문제 2) x부터 y까지 합의 평균을 출력하는 메서드
		int x = 1;
		int y = 10;
		e.getAvgBetweenValues(x, y);

		// 문제3) 2부터 primeNumber까지의 소수를 전부 출력하는 메서드 
		int primeNumber = 20;
		e.printPrimeNums(primeNumber);
		



	}

}
