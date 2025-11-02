package step06_02.method;

import java.io.FileWriter;
import java.io.IOException;

/*
 * 
 *  # 메서드의 4가지 형태
 * 
 * 		- 입력값(파라메타 , 매개변수 , 인수 , 인자 , 아규먼트)과 결과값(return)의 유무에 따라 4가지 형태로 구분할 수 있다.
 * 
 * 		입력값이 있고 , 결과값이 있다. ( 11 )
 * 		입력값이 있고 , 결과값이 없다. ( 10 )
 * 		입력값이 없고 , 결과값이 있다. ( 01 )
 * 		입력값이 없고 , 결과값이 없다. ( 00 )
 * 
 * */

class MethodType {
	
	// 입력값도 없고 결과값도 없는 경우
	void type00() {
		System.out.println("============");
		System.out.println("1. 로그인");
		System.out.println("2. 회원가입");
		System.out.println("3. 종료");
		System.out.println("============");
		System.out.println();
	}
	
	// 입력값은 있고 결과값은 없는 경우
	void type10(String fileName) {
		
		try {
			FileWriter fw = new FileWriter(fileName);
			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
	// 입력값은 없고 결과값은 있는 경우
	double type01() {
		double pi = 3.141592;
		return pi;
	}
	
	
	// 입력값과 결과값이 모두 있는 경우
	int type11(String birth) {
		String temp = birth.substring(0, 4);
		int age = 2024 - Integer.parseInt(temp) + 1;
		return age;
	}
	
	
}

public class MethodEx02 {

	public static void main(String[] args) {

		MethodType object = new MethodType();
		
		// 입력값도 없고 결과값도 없는 경우
		object.type00();
		//scan.close();
		//fr.close();
		//br.close();
		System.out.println();
		
		// 입력값은 있고 결과값은 없는 경우
		object.type10("팀 버너스 리.txt");
		object.type10("데니스리치.pdf");
		object.type10("제임스고슬링.xlsx");
		//fw.write("data");
		
		// 에러 (파라메타의 타입이 일치해야만 한다.)
		//object.type10('C'); 
		//object.type10(100);
		
		// 에러 (파라메타의 개수가 일치해야만 한다.)
		//object.type10("파일1.txt" , "파일2.pdf");
		//object.type10("파일1.txt" , "파일2.pdf" , "파일3.xlsx");
		
		
		// 입력값은 없고 결과값은 있는 경우
		System.out.println("pi : " + object.type01());
		double pi = object.type01();
		System.out.println("pi : " + pi);
		
		//int getPrice = scan.nextInt();
		//String getName = scan.next();
		
		System.out.println();
		
		
		
		// 입력값과 결과값이 모두 있는 경우
		System.out.println("나이 : " + object.type11("19800101") + "살");
		
		int age = object.type11("20000101");
		System.out.println("나이 : " + age + "살");
		
		if (object.type11("20240101") == 1) {
			System.out.println("1살 입니다.");
		}
		
		// int rNum = ran.nextInt(10);
		// String sub = "megait".substring(0, 4);
		// int idx = "megait".indexOf("mega");
		
	}

}


