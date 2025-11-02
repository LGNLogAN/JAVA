package step02_01.array;

import java.util.Arrays;
import java.util.Scanner;

/*
 * # 배열 컨트롤러[1단계] : 삭제
 * 
 * 정답을 보고 소스를 동작을 해본뒤에 소스를 이해하고 코드를 작성해보자.
 * 
 */



public class ArrayEx21_연습 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
				//   0   1   2   3   4  -- 5개
		int[] arr = {10, 20, 30, 40, 50};
		int elementCnt = 5;
		int selectMenu = 0;
		
		while (true) {
			
			System.out.println(Arrays.toString(arr));
			System.out.println();

			System.out.println("[1]삭제");
			System.out.println("[0]종료");
			
			System.out.print("메뉴 선택 : ");
			selectMenu = scan.nextInt();

			if (selectMenu == 1) {
				
				System.out.print("삭제할 값 입력 : ");
				int data = scan.nextInt();
				
				int delIdx = -1; // array 는 0부터 시작하기에 0번째 부터 4번째까지 있으므로 -1 로 초깃값 설정
				for (int i = 0; i < elementCnt; i++) {  // 몇번째에 있는지 찾는 for문
					if (arr[i] == data) {
						delIdx = i;
					}
				}
				
				if (delIdx == -1) { // delIdx 로 몇번째있는 요소인지 전달받은 후 -1 그대로이면 없는 요소인걸 알려주는 코드
					System.out.println("입력하신 값은 존재하지 않습니다.");
				} 
				else { // [10, 20, 30, 40, 50] -> [10, 30, 40, 50, 0]
					for (int i = delIdx; i < elementCnt - 1; i++) {  // Ex) delIdx = 1번째 for문은 1<5-1; 1 2 3 까지 반복
 						arr[i] = arr[i+1];                           // 요소 20이 포함된 1번째를 제외한 왼쪽부분 10(0번째)는 건들지 않고 선택
					}
					elementCnt--;
					arr[elementCnt] = 0; 
				}
				
			}
			else if (selectMenu == 0) {
				scan.close();
				break;
			}

		}
		
	}

}
