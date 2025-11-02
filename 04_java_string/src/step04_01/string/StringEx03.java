package step04_01.string;

/* 
 * # 문자열 관련 메서드(기능)
 * 
 * 1. 문자열.length() 							: 문자열의 길이를 반환한다. (반환타입은 int)
 * 2. 문자열.indexOf("문자열") 					: 특정문자열이 포함된 위치를 반환한다.  (반환타입은 int)
 * 												   같은 문자가 있을경우 맨 앞에 있는 가장 앞에 위치한 문자위치 1개만 반환
 * 												   (참고) lastIndexOf("문자열") : 같은문자가 있을 경우 가장 뒤에 위치한 문자위치 1개만 반환 
 * 3. 문자열.charAt(n번째)      				: 문자열의 n번째 위치에 포함된 문자를 반환한다. (반환 타입은 char)
 * 4. 문자열.substring(index1이상, index2미만)  : 특정문자열의 index1이상 index2미만의 문자열을 잘라서 반환한다. (반환타입은 String)
 *    문자열.substring(index1)  				: 특정문자열의 index1이상부터 끝까지의 문자열을 잘라서 반환한다. (반환타입은 String)
 * 5. 문자열.split("구분자")					: 구분자로 문자열을 잘라서 반환한다. (반환타입은 String 배열)
 * 
 */

public class StringEx03 {

	public static void main(String[] args) {

		String str = "megaIT";
		System.out.println(str);
		System.out.println("\n=======================\n");
		// [1] length() : 문자열의 길이
		System.out.println(str.length());
		int size = str.length();
		System.out.println(size);
		System.out.println("\n=======================\n");

		// [2] indexOf("글자") : 글자가 포함된 인덱스 확인
		System.out.println(str.indexOf("m"));
		System.out.println(str.indexOf("e"));
		System.out.println(str.indexOf("g"));
		System.out.println(str.indexOf("a"));
		System.out.println(str.indexOf("I"));
		System.out.println(str.indexOf("T"));
		System.out.println(str.indexOf("mega"));
		System.out.println(str.indexOf("IT"));
		System.out.println("\n=======================\n");
		
		// [3] charAt(index) : 문자 한개 추출 (인덱싱)

		System.out.println(str.charAt(0));
		System.out.println(str.charAt(1));
		// String ch = str.charAt(2);	
		char ch = str.charAt(2); // 중요 charAt 메서드의 결과는 char 데이터타입이다.
		
		System.out.println(str.charAt(str.length()-1));
		
		for (int i = 0; i < str.length(); i++) {
			System.out.println(str.charAt(i));
		}
		
		System.out.println("\n=======================\n");
		
		// [4] substring() : 문자 여러개 추출 (슬라이싱)
		// 4-1) substring(index1이상, index2미만)
		System.out.println(str.substring(0,4));
		System.out.println(str.substring(4,6));
		// 4-2) substring(index1부터 끝까지)
		System.out.println(str.substring(2));
		System.out.println(str.substring(4));
		
		// [5] split("구분자") : 구분자로 잘라내기
		String str1 = "a/b/c/d/e/f/g";
		String str2 = "aa&bb&cc";
		String str3 = "aaa.bbb.ccc.ddd.eee.fff"; // 예외케이스 . 은 \\. 을 해줘야함 
		
		String[] temp = str1.split("/");
		System.out.println(temp.length);
		for (int i = 0; i < temp.length; i++) {
			System.out.print(temp[i] + " ");
		}
		System.out.println();
		
		temp = str2.split("&");
		System.out.println(temp.length);
		for (int i = 0; i < temp.length; i++) {
			System.out.print(temp[i] + " ");
		}
		System.out.println();
		
		temp = str3.split("\\.");
		System.out.println(temp.length);
		for (int i = 0; i < temp.length; i++) {
			System.out.print(temp[i] + " ");
		}
		System.out.println();
		System.out.println();
		
		
		// 참고 ) 문자열 비교 : compareTo();
		String str4 = "씨"; // 맨 앞자리부터 비교하면서 나간다 문자열이 다를경우에는 어떤식으로 비교? 앞자리만하는지 확인
		String str5 = "자바";
		String str6 = "파이썬";
		String str7 = "씨";
		
		// 왼쪽데이터(기준)가 작을 경우 음수가 반환된다. A > B = -n
		System.out.println(str4.compareTo(str5));
		System.out.println(str4.compareTo(str6));
		
		// 왼쪽데이터(기준)가 더 클 경우 양수가 반환된다. A < B = +n
		System.out.println(str6.compareTo(str4));
		System.out.println(str6.compareTo(str5));
		
		// 양쪽데이터가 같을 경우에는 0이 반환된다.
		System.out.println(str4.compareTo(str7));
		
		
	}

}
