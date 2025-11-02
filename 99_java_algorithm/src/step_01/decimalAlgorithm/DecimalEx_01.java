package step_01.decimalAlgorithm;


/*
 * [ N 의 소수 판별 1 ]
 * n 값을 대입하면 그 n이 소수인지 아닌지 구분 해주는 알고리즘이다.
 * 
 * 
 * [ 코드 설명 ]
 * 
 * 0 , 1 은 소수가 아니다
 * 2 는 소수다.
 * 1 과 자신을 제외해야한다.
 * 
 * 2 부터 N 까지 증가하는 수를 N과 나눠서 나머지가 0 이면 소수가 아니므로 false 를 반환해주는 방식이다
 * 
 *
 *
 * 이 식의 시간 복잡도는 O(n) 이다 ( 밑 예시의 N 의 값 33번이면 33번 반복 )
 */


class DecimalAlgorithm_1{
	
	public static boolean isPrime(int num) {
		if(num < 2) {return false;}
		else if(num == 0) {return false;}
		
		return true;
	}
	
	public static boolean isDecimal_1(int num) {
		
		if(isPrime(num)==false) {
			return false;
		}
		
		for (int i = 2; i < num; i++) {
			if(num % i == 0) {return false;}
		}
		return true;
	}
	
	
}


public class DecimalEx_01 {
	public static void main(String[] args) {
		System.out.println(DecimalAlgorithm_1.isDecimal_1(2));
	}
}
