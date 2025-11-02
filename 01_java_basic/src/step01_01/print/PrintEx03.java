package step01_01.print;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PrintEx03 {

	public static void main(String[] args) {

		/*
		 * 
		 *  # 이스케이프 문자 ( escape sequence ) 
		 * 
		 * 	1) \n : 줄바꿈
		 *  2) \t : tab
		 *  3) \\ : 문자 자체 " (문법x)
		 *  4) \" : 문자 자체 " (문법x)
		 * 
		 */
		System.out.println("1)로그인\n2)회원가입\n3)공지사항");
		System.out.println("1)로그인\t2)회원가입\t3)공지사항");
		System.out.println("C:\\coupang\\product\\img");
		System.out.println("\"안녕하세요.\"");
		System.out.println();
		
		 /* 
		 *  서식 문자 출력
		 *  
		 *  1) %d : 정수
		 *  2) %f : 실수
		 *  3) %c : 단일 문자
		 *  4) %s : 문자열
		 *  
		 *  5) %.1f : 소수점 1자리 까지 출력(반올림)
		 * 	   %.2f : 소수점 2자리 까지 출력(반올림)
		 *     %.3f : 소수점 3자리 까지 출력(반올림)
		 */
		
		System.out.printf("%d\n" , 10);
		
		System.out.printf("%f\n" , 3.14); // 소수점 6자리
		System.out.printf("%.1f\n" , 3.14); // 소수점 6자리
		System.out.printf("%.2f\n" , 3.14); // 소수점 6자리
		System.out.printf("%.3f\n" , 3.14); // 소수점 6자리
		
		System.out.printf("%c\n" , '#');
		
		System.out.printf("%s\n" , "글자");
		
		System.out.println();
		
		/*
		 *  
		 *  # String.format("형식");  
		 *  
		 *  - 문자열의 형식을 지정한다.
		 *  
		 * */
		String testData1 = String.format("test : %d , %d , %d " , 1 , 3 , 5 );
		System.out.println(testData1);
		String testData2 = String.format("총점 : %d / 평균 : %f",  300 ,  100.0);
		System.out.println(testData2);

		/*
		 * 
		 *  # 시간형식 (Timestamp)
		 *  
		 *  1) new Date()
		 *  
		 *   - 현재시간 정보를 생성한다.
		 *   
		 *  	java.util.Date > 날짜 + 시간
		 *  	java.sql.Date  > 날짜
		 *  
		 *  
		 *  2) System.currentTimeMillis()
		 *   
		 * 	- 1970년 1월 1일 자정 부터 이 메소드가 실행되는 순간까지 지나온 시간을 밀리초(1/1000초) 단위로 얻어온다.
		 *   - 13자리의 숫자를 얻어오기 때문에 int로 처리하면 에러가 발생되므로 long으로 저장한다.
		 *   
		 *   
		 *   
		 *  # 시간 출력 형식 SimpleDateFormat
		 *   
		 *   - 날짜 및 시간 출력 서식 지정 방법은 SimpleDateFormat 객체를 사용하여 구현한다.
		 *   - SimpleDateFormat 변수명 = new SimpleDateFormat("날짜 및 시간 서식"); 형태로 객체를 생성한다.
		 *   - [ 대표서식 ]
		 *   	  yyyy(년도) MM(월) dd(일) hh(시) mm(분) ss(초)
		 *   - 상세 서식은 구글에서 "simpledateformat 형식"을 검색하여 사용한다.
		 *   - sdf.format(date); 메서드를 사용하여 날짜 표현식을 지정한다.
		 *   - 중요)날짜타입 데이터에서 글자타입으로 데이터의 형이 변환된다.
		 *   
		 */
		
		Date now1 = new Date();
		System.out.println(now1);
		
		long now2 = System.currentTimeMillis();
		System.out.println(now2);
		
		/*
		 * # 숫자 형식
		 * 
		 * 1) DecimalFormat df = new DecimalFormat("숫자 서식");
		 *  - 숫자 서식은  "#,##0"을 쓰고 필요한 문자를 앞 또는 뒤에 붙여주어 표현한다.
		 *  - .format(숫자데이터); 메서드를 사용하여 숫자 출력형식을 지정한다.
		 *  - 상세 서식은 구글에서 "DecimalFormat 형식"을 검색하여 사용한다.
		 *  - 중요)숫자 타입에서 글자타입으로 데이터의 형이 변환된다.
		 *  
		 * */
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd");
		
		String format1 = sdf.format(now1);
		String format2 = sdf.format(now2);
		
		System.out.println(format1);
		System.out.println(format2);
		
		sdf = new SimpleDateFormat("yyyy년MM월dd일");
		
		format1 = sdf.format(now1);
		format2 = sdf.format(now2);
		
		System.out.println(format1);
		System.out.println(format2);
		
		int salary1 = 10000;
		int salary2 = 100000;
		int salary3 = 1000000;
		
		DecimalFormat df = new DecimalFormat("#,##0");
		String number1 = df.format(salary1);
		System.out.println(number1);
		System.out.println("number2 : $" + df.format(salary2));
		System.out.println("number3 : " + df.format(salary3)+'원');
	}

}
