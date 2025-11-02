package step03_01.arrayAdvanced;

import java.util.Scanner;

/*
 * 
 * # 배열 컨트롤러[2단계] : 어레이리스트(ArrayList)
 * 
 * 1. 추가
 * . 데이터를 입력받아 순차적으로 추가
 * 2. 삭제(인덱스)
 * . 인덱스를 입력받아 해당 위치의 데이터 삭제
 * 3. 삭제(데이터)
 * . 데이터를 입력받아 삭제
 * . 없는 데이터 입력 시 예외처리
 * 4. 삽입
 * . 인덱스와 데이터을 입력받아 삽입
 * 
 */



public class ArrayEx35 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		int[] arr = null;
		int elementCnt = 0;
		
		while (true) {
			
			for (int i = 0; i < elementCnt; i++) {
				System.out.print(arr[i] + " ");
			}
			System.out.println();
			
			System.out.println("[어레이리스트 컨트롤러]");
			System.out.println("[1]추가");
			System.out.println("[2]삭제(인덱스)");
			System.out.println("[3]삭제(데이터)");
			System.out.println("[4]삽입");
			System.out.println("[0]종료");
			
			System.out.print("메뉴 선택 : ");
			int sel = scan.nextInt();
			if (sel == 1) { // 1 선택 후 20를 입력
				if (elementCnt == 0) { // 맨 처음 상태이기에 ElementCnt 는 0 따라서 arr은 { 0 } 이러한 배열 생성
					arr = new int[elementCnt + 1]; // 그 후 if 문 아래 입력한 값을 대입해서 arr { 20 } 이렇게 되고 element++ 로 element가 1 이 됨
				}
				else if (elementCnt > 0){ // arr = { 20 } 
					int[] temp = arr; // arr = { 20 } temp = { 20 } - 동일한 주소값 할당
					arr = new int[elementCnt + 1]; // arr에게 new 로 새로운 주솟값을 할당 element+1 이므로 arr = { 0 , 0 } 
					// temp는 이전 { 20 } 의 주솟값을 그대로 받고 arr 은 새로운 배열을 할당하게 되는것
					for (int i = 0; i < elementCnt; i++) { // 따라서 element = 1 값으로 한번 반복하는데 [ arr = { 0 , 0 } , temp { 20 } ]
						arr[i] = temp[i]; // arr[0] = temp[0]  arr = { 20 , 0 } 이 상태로 if 문 탈출
					}
					
					temp = null;
				}
				System.out.print("[추가]데이터 입력 : ");
				int data = scan.nextInt();
				
				arr[elementCnt] = data;
				elementCnt++;
			}
			else if (sel == 2) { // TestCase1 { 20 , 20 , 30 } element = 3 입력 : 1 && TestCase2 { 20 , 20 , 30 , 40 } element = 4 입력 : 2
				System.out.print("[삭제]인덱스 입력 : ");
				int delIdx = scan.nextInt();
				
				if (elementCnt - 1 < delIdx || delIdx < 0) { // elementCnt-1 < delIdx ( elementCnt-1는 배열의 길이이다 배열의 길이보다 크면 false
					System.out.println("[메세지]해당 위치는 삭제할 수 없습니다."); //   delIdx < 0 은 찾고자하는 배열의 위치가 -1는 없다 )
					continue;
				}
				
				if (elementCnt == 1) {
					arr = null; // elementCnt 값이 1 이라는건 배열에 요소가 하나밖에 없단 뜻이므로 그냥 arr 을 바로 초기화해버림
				}
				else if (elementCnt > 1) { 
					int[] temp = arr; // 백업용 temp 생성 [ TestCase1) temp = { 20 , 20 , 30 } ] [ TestCase2 temp = { 20 , 20 , 30 , 40 } ]
					arr = new int[elementCnt - 1]; // arr에는 요소값(elementCnt) 하나가 빠졌으니 배열의 길이도 하나 줄어야함 따라서 -1을 해줌
					// TestCase1 arr = { 0 , 0 } temp = { 20 , 20 , 30 } | 예상값 = { 20 , 30 }
					// TestCase2 arr = { 0 , 0 , 0 } temp = { 20 , 20 , 30 , 40 } | 예상값 = { 20 , 20 , 40 }
					for (int i = 0; i < delIdx; i++) {
						arr[i] = temp[i]; // TestCase1 arr = { 20 , 0 }  TestCase2 arr = { 20 , 20, 0 }
					}
					for (int i = delIdx; i < elementCnt - 1; i++) {
						arr[i] = temp[i + 1]; // arr = { 20 , 30 }
					}
					temp = null; // temp 초기화
				}
				
				elementCnt--; // 요소 하나 줄었으니 --
			}
			else if (sel == 3) {
				System.out.print("[삭제]데이터 입력 : ");
				int delData = scan.nextInt();
				
				int delIdx = -1;
				for (int i = 0; i < elementCnt; i++) {
					if (arr[i] == delData) {
						delIdx = i;
					}
				}
				
				if (delIdx == -1) {
					System.out.println("[메세지]입력하신 데이터는 존재하지 않습니다.");
					continue;
				}
				
				if (elementCnt == 1) {
					arr = null;
				}
				else if (elementCnt > 1) {
					int[] temp = arr;
					arr = new int[elementCnt - 1];
					
					int j = 0;
					for (int i = 0; i<elementCnt; i++) {
						if (i != delIdx) {
							arr[j++] = temp[i];
						}
					}
					
					temp = null;
				}
				
				elementCnt--;				
			}
			else if (sel == 4) {
				System.out.print("[삽입]인덱스 입력 : ");
				int insertIdx = scan.nextInt();
				
				if (elementCnt < insertIdx || insertIdx < 0) {
					System.out.println("[메세지]해당 위치는 삽입할 수 없습니다.");
					continue;
				}
				
				System.out.print("[삽입]데이터 입력 : ");
				int insertData = scan.nextInt();
				
				if (elementCnt == 0) {
					arr = new int[elementCnt + 1];
				}
				else if (elementCnt > 0) {
					int[] temp = arr;
					arr = new int[elementCnt + 1];
					
					int j = 0;
					
					for (int i = 0; i < elementCnt + 1; i++) {
						if (i != insertIdx) {
							arr[i] = temp[j++];
						}
					}
					temp = null;
				}
				
				arr[insertIdx] = insertData;
				elementCnt++;
			}
			else if (sel == 0) {
				break;
			}
		}

		scan.close();

	}

}