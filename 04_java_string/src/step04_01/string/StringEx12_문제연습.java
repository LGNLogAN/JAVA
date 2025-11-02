package step04_01.string;

import java.util.Iterator;
import java.util.Scanner;

/*
 * # 쇼핑몰 [장바구니]
 * 1. 로그인 후 쇼핑 메뉴를 선택하면, 다음과 같이 상품목록을 보여준다.
 * 	1) 사과
 *  2) 바나나
 *  3) 딸기
 * 2. 번호를 선택해 상품을 장바구니에 담을 수 있다.
 * 3. 로그인 회원의 인덱스 번호는 각 행의 첫번째 열에 저장한다.
 * 4. 해당 회원이 구매한 상품의 인덱스 번호는 각 행의 두번째 열에 저장한다.
 * 예)
 * {
 * 		{0, 1},				qwer회원 			> 사과구매
 * 		{1, 2},				javaking회원 		> 바나나구매
 * 		{2, 1},				abcd회원			> 사과구매
 * 		{0, 3},				qwer회원			> 딸기구매
 * 		...
 * }
 */



public class StringEx12_문제연습 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		String[] ids = {"qwer", "javaking", "abcd"};
		String[] pws = {"1111",     "2222", "3333"};
		String[] items = {"RTX4080" , "7950x3D" , "RAM16GB" , "SSD2TB" };
		
		String[][] cart = new String[100][2];
		
		int itemCnt = 1;
		int RTX4080 = 1;
		int Ryzen7950x3D = 1;
		int RAM16GB = 1;
		int SSD2TB = 1;
		int identifier = -1;
		
		while(true) {
			if(identifier == -1) {
				System.out.println("---------------------");
				System.out.println("상태 : 로그아웃");
				System.out.println("---------------------");
			}else if(identifier == 1) {
				System.out.println("---------------------");
				System.out.println("상태 : 접속 중");
				System.out.println("---------------------");
			}
			
			System.out.println("[MEGA MART]");
			System.out.println("[1]로 그 인");
			System.out.println("[2]로그아웃");
			System.out.println("[3]쇼     핑");
			System.out.println("[4]장바구니");
			System.out.println("[0]종     료");
			
			System.out.print("메뉴 선택 : ");
			int sel = scan.nextInt();
			
			if		(sel == 1) {
				System.out.print("ID > ");
				String id = scan.next();
				System.out.print("PWD > ");
				String pwd = scan.next();
				
				for (int i = 0; i < ids.length; i++) {
					if(id.equals(ids[i]) && pwd.equals(pws[i])) {
						identifier = 1;
						continue;
					}	
				}
				
				if(identifier == 1) {
					System.out.println("로그인 성공");
				}else {
					System.out.println("로그인 실패");
				}
				
			}
			if(identifier == 1) {
				if (sel == 2) {
					identifier = -1;
					System.out.print("로그아웃 중...");
					continue;
				}
				else if (sel == 3) {
					
					for (int i = 0; i < items.length; i++) {
						System.out.println("["+(i+1)+"] "+items[i]);
						itemCnt++;
					}
					System.out.println("[" + (items.length+1) +"] 뒤로가기"); // 우선 연산자
					
					while(true) {
						System.out.print("구매하시는 상품번호를 입력해주세요 > ");
						int num = scan.nextInt();
						if(num == 5) {
							break;
						}
						cart[num][0] = items[num-1];
						
						if(num == 1) {
							cart[num][1] = String.valueOf(RTX4080);
							RTX4080++;
						}else if(num == 2) {
							cart[num][1] = String.valueOf(Ryzen7950x3D);
							Ryzen7950x3D++;
						}else if(num == 3) {
							cart[num][1] = String.valueOf(RAM16GB);
							RAM16GB++;
						}else if(num == 4) {
							cart[num][1] = String.valueOf(SSD2TB);
							SSD2TB++;
						}
					}
				}
				
				
				else if (sel == 4) {
					for (int i = 1; i < itemCnt; i++) {
						if(cart[i][0] != null) {
							System.out.println("["+i+"] "+cart[i][0] + " : " + cart[i][1]);							
						}
					}
				}
			}else {
				System.out.println("로그인 후 이용 해주세요 !");
			}
			
			if(sel == 0) {
				System.out.println("종료 중....");
				break;
			}
			
		}


		scan.close();
	}

}
