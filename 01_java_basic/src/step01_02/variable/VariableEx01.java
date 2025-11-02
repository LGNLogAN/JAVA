package step01_02.variable;

/*
 * 
 *  # 변수 ( variable )
 *  
 *  - 단 하나의 값을 저장할 수 있는 메모리 공간
 *  
 *  	1) 변수의 선언 그리고 초기화
 *  	
 *  	변수의 선언 	: int nData;	// 메모리 공간 할당
 *  	변수의 초기화	: nData = 0;    // 값 저장
 *  
 *  	
 *  	2) 변수의 선언과 동시에 초기화
 *  	
 *  	int nData = 0;
 *  	
 *  
 *  	3) 변수의 특징
 *  	
 *  	3-1) 변수는 변수 하나당 값을 한개만 저장할 수 있다. [ 고유성 ]
 *  	3-2) 새로운 값이 변수에 저장되면 이전값은 사라진다.
 *  
 * 
 * */


public class VariableEx01 {

	public static void main(String[] args) {
	
		// 1. 정수 : Integer(int)		
		int memberAge;
		memberAge = 20;
		System.out.println(memberAge);
		// 2. 실수 : double
		double memberWeight = 80.14;
		System.out.println(memberWeight);
		// 3. 문자 1개 : character(char)
		char memberGenderEng = 'm';
		char memberGenderKor = '남';
		System.out.println(memberGenderEng);
		System.out.println(memberGenderKor);
		// 4. 문자열 : String
		String subjectName = "web dev";
		System.out.println(subjectName);
		// 5. 참과 거짓 : boolean
		boolean isMember = true;
		System.out.println(isMember);
		// 변수의 특징 (고유성)
		int productPrice = 18000;
		//int productPrice = 19000; // 똑같은 이름의 변수 생성 불가 {Duplicate loacl variable (중복된 변수)}
		productPrice = 19800; // 자료형(data type)을 생략했으므로 기존 변수의 데이터를 수정한다.
		productPrice = 22000;
		System.out.println(productPrice); // 가장 최근데이터 1개만 저장되어 있다.
		// 변수의 초깃(init)값
		int deliveryPrice = 0;
		System.out.println(deliveryPrice); // 변수를 초기화하지 않으면 가비지(garbage) 데이터가 변수에 저장된다.
		
		// 초기화 예시
//		int age = 0;
//		double rate = 0.0;
//		char agreeYn = 0;
//		boolean isChecked = false;
//		String account = null;
	}

}
