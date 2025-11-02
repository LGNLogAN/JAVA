package step04_01.string;


public class StringEx05_문제연습 {

	public static void main(String[] args) {

		String jumin = "890101-2012932";
		// 문제 1) 나이 출력
		// 정답 1) 36세
		
		int nYear = 2025;
		int year = 1900+Integer.parseInt(jumin.substring(0,2));
		System.out.println(year);
		System.out.println(nYear - year + "살");
		// 문제 2) 성별 출력
		// 정답 2) 여성
		
		if(jumin.substring(7,8).equals("1")) {
			System.out.println("남성");
		}else if(jumin.substring(7,8).equals("2")) {
			System.out.println("여성");
		}
	}

}
