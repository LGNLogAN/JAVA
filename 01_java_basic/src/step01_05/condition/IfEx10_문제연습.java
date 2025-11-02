package step01_05.condition;

import java.util.Scanner;

/*
 * # 로그인[3단계]
 * 
 * 1. id를 입력받아 dbId와 일치할 경우에만 pw를 입력할 수 있다.
 * 2. id가 틀린 경우, "id를 확인해주세요"라는 메세지를 출력한다.
 * 3. pw가 틀린 경우, "pw를 확인해주세요"라는 메세지를 출력한다.
 * 4. id와 pw와 모두 일치하는 경우, "로그인 성공"라는 메세지를 출력한다.
 */
public class IfEx10_문제연습 {
	public static void main(String[] args) {
		int dbId = 1234;
		int dbPw = 1111;
		int getPw = 0;
		int getId = 0;
		Scanner s = new Scanner(System.in);
		
		System.out.println("ID를 입력해주세요 : ");
		getId = s.nextInt();
		if(dbId != getId) {
			System.out.println("ID를 확인해주세요");
		}
		
		if(dbId == getId) {
			System.out.println("PW를 입력해주세요 : ");
			getPw = s.nextInt();
			if(dbPw!=getPw) {
				System.out.println("PW를 확인해주세요");
			}
		}
		

		
		if(dbId == getId && dbPw == getPw) {
			System.out.println("로그인 성공");
		}
		s.close();
	}
}
