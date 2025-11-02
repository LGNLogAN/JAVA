package step_01.decimalAlgorithm;


/*
 * [ N 의 소수 판별 2 ]
 * n 값을 대입하면 그 n이 소수인지 아닌지 구분 해주는 알고리즘이다.
 * 
 * 
 * [ 코드 설명 ]
 * 기존 소수를 구하는 방식에서 제곱근을 사용하여 만든 알고리즘이다
 * 시간 복잡도는 O(n/2) 이다. 기존 소수판별기보다 연산 횟수를 절반으로 줄인 버전
 * 
 * [ 제곱근 설명 ]
 * num = 32 ) 32 의 약수는 1 , 2 , 4 , 8 , 16 , 32 이다. 여기서 32의 제곱근은 5.65685.. . 이걸 정수로 5라고 하고
 * 		      32의 약수는 대칭을 이루기 때문에 5 이하의 약수들만 나눠서 나머지 값을 확인하는 법이다. 
 * 		      이러면 불필요한 연산을 줄일 수 있어서 엄청 큰 수를 대입했을때 이전 방법보다 비교적 연산속도가 빠를 수 있다.
 * 
 * 
 * 
 */
class DecimalAlgorithm_2{
	
	public static boolean isDecimal_2(int num) {
		if(DecimalAlgorithm_1.isPrime(num) == false) {
			return false;
		}
		
		for (int i = 2; i < Math.sqrt(num); i++) {
			if(num % i == 0) {
				return false;
			}
		}
		
		return true;
	
	}
	
}

public class DecimalEx_02 {
	
	
	public static void main(String[] args) {
		System.out.println(DecimalAlgorithm_2.isDecimal_2(10));
	}
}
