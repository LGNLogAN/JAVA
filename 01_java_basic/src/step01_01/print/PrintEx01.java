package step01_01.print; // 1) 패키지선언문은 '항상' 첫줄에 작성한다.

// 2-0) 주석(comment) : 설명문을 작성하기위한 문법으로 프로그램의 실행에 영향을 미치지 않는다.

// 2-1) 라인(line) 주석 : 한줄로 주석

/*
 * 2-2) 블록(block) 주석 : 여러줄 주석
 * 000책임연구원 000부장의 언제 000지시를 받아서
 * 아래의 코드를 000게 수정하였음
 * */

/*
 *  3) 에디터 화면 확대 및 축소 : ctrl + [+] , ctrl + [-]
 *  
 *  
 *  4) 뒤로 되돌리기(redo)  : ctrl + z
 *    앞으로 되돌리기(undo) : ctrl + y
 * 
 * 
 *  5) 저장 : ctrl + s  ,  저장하지 않았을 경우 파일명 왼쪽에 *표시가 나옴. ( 항상 저장하는 습관 권장 )
 *  
 *  
 *  6) 출력문 자동완성
 *  
 *  	6-1) sysout + ctrl + space
 *  
 *  
 *  7) 유용한 단축키 
 *  
 * 		7-1) 복사    			  : ctrl + alt + 위 or 아래 방향키
 * 		7-2) 이동     			  : alt + 위 or 아래 방향키
 * 		7-3) 블록잡기 			  : shift + 위 or 아래 방향키
 * 		7-4) 삭제     			  : ctrl + d
 * 	    7-5) 단어 찾기 			  : ctrl + f
 * 	    7-6) 화면 최대화 & 최소화     : ctrl + m
 *      7-7) 코드 실행              : ctrl + f11
 *  
 * */

public class PrintEx01 {
	
	public static void main(String[] args) { // main 함수(기능)의 영역 {} 안에서 프로그래밍을 한다.
		
		// tab 으로 들여쓰기한 이후에 코드를 작성한다.
		// System.out.println(데이터); -> 1) 데이터를 console 화면에 출력한다. 2) 줄을 바꾼다
		System.out.println("===========");
		System.out.println("메뉴 선택");
		System.out.println("===========");
		
		// 출력데이터가 없으면 줄바꿈기능만 적용하여 한 줄을 띄운다.(개행)
		System.out.println();
		System.out.println();
		System.out.println();
		
		System.out.println("1) 데이터 전체조회(list)");
		System.out.println("2) 데이터 상세조회(detail)");
		System.out.println("3) 데이터 추가(insert)");
		System.out.println("4) 데이터 수정(update)");
		System.out.println("5) 데이터 삭제(delete)");
		
		System.out.println();
		// System.out.print(데이터); -> 1) 데이터를 console 화면에 출력한다. 
		System.out.print("- 상품 주문 정보 [ ");
		System.out.print("가격 : 10000원 / ");
		System.out.print("할인률 : 10% / ");
		System.out.print("결제금액 : 9000 ] -");
	}
	
}
