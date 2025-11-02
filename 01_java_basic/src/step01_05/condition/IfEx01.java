package step01_05.condition;

public class IfEx01 {
	/*
	 * 
	 *  # 조건문 if 
	 * 
	 *  조건식이 true이면 실행되는 구문 ( false면 실행 x )
	 *  
	 *  [ 형식 ]
	 *  
	 *  if (조건식) {
	 *  
	 *  	조건식이 true일때 실행할 명령어;
	 *  
	 *  }
	 * */
	public static void main(String[] args) {
		System.out.println("명령어 1");
		if (true) {
			// if문 안에 속한 명령어는 tab으로 들여쓰기한 후에 작성한다.
			System.out.println("IF문");
		}
		if (false) {
			// if문 안에 속한 명령어는 tab으로 들여쓰기한 후에 작성한다.
			System.out.println("Dead Code");
		}
		
		int number = 3;
		
		if ( number % 2 == 0 ) System.out.println("짝수입니다");
		if ( number % 2 == 1 ) {
			System.out.println("홀수입니다");
		}
		
	}
	
}
