package step01_05.condition;

import java.util.Scanner;

/*
 * # 놀이기구 이용제한
 * 
 * 1. 키를 입력받는다.
 * 2. 입력받은 키가 120 이상이면, 놀이기구를 이용할 수 있다.
 * 3. 키가 120 미만이면, 놀이기구를 이용할 수 없다.
 * 4. 단, 부모님과 함께 온 경우 놀이기구 이용이 가능하다.
 *    예) 부모님과 함께 오셨나요?(yes:1, no:0)
 */


public class IfEx09_문제연습 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int isTogether;
		System.out.print("키를 입력해주세요 : ");
		int getTall = s.nextInt();
		
		if(getTall >= 120) {
			System.out.println("놀이기구를 사용할 수 있습니다.");
		}
		if(getTall<120) {
			System.out.print("놀이기구를 이용하실 수 없습니다.\n부모님이 동행하시면 가능합니다.\n");
			System.out.print("부모님과 함께 오셨나요?(yes:1, no:0) : ");
			isTogether = s.nextInt();
			if(isTogether==1) {
				System.out.println("이용이 가능합니다");
			}
			if(isTogether==0) {
				System.out.println("이용이 불가합니다");
			}
			
		}
	}
}
