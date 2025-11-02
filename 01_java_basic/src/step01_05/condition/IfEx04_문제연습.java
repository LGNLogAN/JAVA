package step01_05.condition;
/*
 * # 로그인[1단계]
 * 
 * 1. id와 pw를 입력받는다.
 * 2. 입력받은 데이터와 db데이터를 비교해 로그인 처리를 진행한다.
 *    (db > database > 저장되어있는 데이터) 
 * 예) 로그인 성공 or 로그인 실패
 * 
 */

import java.util.Scanner;

public class IfEx04_문제연습 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		int dbId = 1234;
		int dbPw = 1111;
		
		System.out.print("ID를 입력해주세요 : ");
		int getDbId = s.nextInt();
		
		System.out.print("PW를 입력해주세요 : ");
		int getDbPw = s.nextInt();
		
		if(getDbId == dbId && getDbPw == dbPw) {
			System.out.println("로그인 완료");
		}
		if (getDbId != dbId || getDbPw != dbPw) {
			System.out.println("로그인 실패");
		}
		
		
		s.close();
	}
}
