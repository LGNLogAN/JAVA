package step01_05.condition;

/*
 * # 중첩 if문
 * 
 * - if문에 종속된 명령어에 if문이 중첩으로 사용되는 형태
 * 
 * */

public class IfEx08 {
	public static void main(String[] args) {
		
		int grade = 100;
		
		if(grade >= 60) {
			if(grade==100) {
				System.out.println("만점");
			}
			System.out.println("합격");
		}
		if(grade < 60) {
			System.out.println("불합격");
		}
		
	}
}
