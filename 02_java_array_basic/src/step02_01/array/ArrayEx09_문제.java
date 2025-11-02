package step02_01.array;

import java.util.Arrays;
import java.util.Scanner;

/*
 * 
 * # 영화관 좌석예매
 * 
 * 1. 사용자로부터 좌석번호(index)를 입력받아 예매하는 시스템이다.
 * 2. 예매가 완료되면 해당 좌석 값을 'O'로 변경한다.
 * 3. 이미 예매가 완료된 좌석은 재구매할 수 없다.
 * 4. 한 좌석당 예매 가격은 12000원이다.
 * 5. 프로그램 종료 후, 해당 영화관의 총 매출액을 출력한다.
 * 예)
 * [X] [X] [X] [X] [X] [X] [X]
 * 
 * 1. 좌석 예매
 * 2. 종료
 * 
 * (1번 입력)
 * 
 * 좌석선택(1~7) : 1
 * [O] [X] [X] [X] [X] [X] [X]
 * 
 * 1. 좌석 예매
 * 2. 종료
 * 
 * (1번 입력)
 * 
 * 좌석선택(1~7) : 3
 * 
 * [O] [X] [O] [X] [X] [X] [X]
 * 
 * 1. 좌석 예매
 * 2. 종료
 *
 * (1번 입력)
 * 
 * 좌석선택(1~7) : 3
 * 이미 예매가 완료 되었습니다.
 * 
 * [O] [X] [O] [X] [X] [X] [X]
 * 
 * 1. 좌석 예매
 * 2. 종료
 * 
 * (2번 입력)
 * ----------------------
 * 매출액 : 24000원
 * 
 */


public class ArrayEx09_문제 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		char seat[] = {'X', 'X', 'X', 'X', 'X', 'X', 'X'};
		boolean isFull = true;
		int resv = 0;
		int totalMoney = 0;
		System.out.println("좌석 예매 프로그램");
		while(isFull) {
			System.out.println("1. 좌석 예매\n2. 종료");
			int answer = scan.nextInt();
			if (answer==1) {
				System.out.println("현 좌석 현황\n"+Arrays.toString(seat));
				System.out.print("예약하실 좌석번호를 선택해주세요(1~7) : ");
				resv = scan.nextInt();
				if(seat[resv-1]=='X') {
					System.out.println(resv+"번 예약완료되었습니다");
					seat[resv-1] = 'O';
					totalMoney += 12000;
				}else {
					System.out.println("이미 예약이 완료되었습니다. 메인 화면으로 돌아갑니다");
					continue;
				}
				
			}else {
				System.out.println("프로그램을 종료합니다.");
				isFull = false;
			}
			
		}
		
		System.out.println("좌석 현황 : "+Arrays.toString(seat));
		System.out.println("매출액 : " + totalMoney+"원");
		
		scan.close();
	}
	
}
