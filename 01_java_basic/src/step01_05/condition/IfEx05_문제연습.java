package step01_05.condition;

import java.util.Scanner;

/*
 * # 로그인[2단계]
 * 
 * 1. id와 pw를 입력받아 회원가입을 진행한다.
 * 2. 이후 로그인을 위해 다시 id와 pw를 입력받는다.
 * 3. 가입 후 저장된 데이터와 로그인 시 입력받은 데이터를 비교한다.
 * 예) 로그인 성공 or 로그인 실패
 */


public class IfEx05_문제연습 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int dbId = 0;
		int dbPw = 0;
		
		System.out.print("[ 회원가입 ] \n아이디를 입력해주세요 : ");
		dbId = s.nextInt();
		System.out.print("[ 회원가입 ] \n비밀번호를 입력해주세요 : ");
		dbPw = s.nextInt();
		
		System.out.print("[ 로그인 ]\n아이디를 입력해주세요");
		int getId = s.nextInt();
		System.out.print("[ 로그인 ] \n비밀번호를 입력해주세요 : ");
		int getPw = s.nextInt();
		
		if (dbId == getId && dbPw == getPw) {
			System.out.println("로그인 성공");
		}
		if (dbId != getId || dbPw == getPw) {
			System.out.println("로그인 실패");
		}
	
		s.close();
	}

}
