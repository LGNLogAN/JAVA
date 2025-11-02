package step02_01.array;

import java.util.Arrays;
import java.util.Scanner;

/*
 * # 배열 컨트롤러[1단계] : 최종
 * 
 *  19번 20번 21번의 문제를 한 코드로 병합하여 보세요.
 * 
 * 1) 추가
 * 2) 삽입
 * 3) 삭제
 * 
 * 2024-05-02 16:15
 * elementCnt 값과 elementCnt 차이가 있는지 없는지 확인
 * 
 * 2024-05-19 22:17
 * elementCnt 와 elementCnt 둘의 변수를 비교하는건 오타같고 elementLength 의 다른 변수를 만들어서 비교하려고했던거같은데
 * 둘이 이름만 다를뿐 똑같은 역할을 하는건 다름없음.
 * 
 *  정답 없음
 */


public class ArrayEx22_연습 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		int[] arr = {10 , 20 , 0 , 0 , 0 , 0 , 0 , 0 , 0 , 0};
		int elementCnt = 2;
		int selectMenu = 0;
		
		while (true) {
			System.out.println(Arrays.toString(arr));
			System.out.println("\n1 추가");
			System.out.println("2 삽입");
			System.out.println("3 삭제");
			System.out.println("4 종료\n");
			System.out.print("입력 : ");
			selectMenu = scan.nextInt();
			
			
			if(selectMenu == 1) {
				System.out.print("추가하시는 숫자를 입력해주세요 : ");
				int data = scan.nextInt();
				
				if(elementCnt == arr.length) {
					System.out.println("더 이상 추가할 수 없습니다");
					continue;
				}
				
				arr[elementCnt] = data;
				elementCnt++;
				
			}else if(selectMenu == 2) { // {10 , 20 , 0 , 0 , 0 , 0 , 0 , 0 , 0 , 0}; elememt = 2; locate = 1;
				System.out.print("삽입하려는 위치를 입력해주세요( 0 ~ 9 ) : ");
				int locate = scan.nextInt();
				
				if(locate < 0 || locate >= elementCnt) {
					System.out.println("입력하신 위치에는 삽입불가능합니다.");
					continue;
				}
				
				System.out.print("삽입하시는 값을 입력해주세요 : ");
				int data = scan.nextInt();
				
				for(int i = elementCnt; i > locate; i--) {
					arr[i] = arr[i-1];
				}
				arr[locate] = data;
				elementCnt++;
				
			}else if(selectMenu == 3) {
				System.out.print("삭제하고 싶으신 값을 입력해주세요 : ");
				int idx = scan.nextInt();
				int delIdx = -1;
				
				for(int i = 0; i < elementCnt; i++) {
					if(arr[i]==idx) {
						delIdx = i;
					}
				}
				
				if(delIdx == -1) {
					System.out.println("입력하신 숫자가 존재하지 않습니다");
					continue;
				}
				
				for(int i = delIdx; i < elementCnt -1; i++) {
					arr[i] = arr[i+1];
					
				}
				elementCnt--;
				arr[elementCnt] = 0;
			}else if(selectMenu == 4){
				System.out.println("프로그램 종료");
				break;
				
			}else {
				System.out.println("등록되지않은 명령어 입니다.");
			}
			
		}
		scan.close();
	}
	
}
