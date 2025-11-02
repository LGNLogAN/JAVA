package step04_01.string;


public class StringEx07_문제연습 {

	public static void main(String[] args) {
		
		// 문제) 이름은 name배열에 성적은 score배열에 각각 저장 및 출력
		
		String str = "김철수/87,이만수/42,이영희/95";
		
		String[] name = new String[3];
		int[] score = new int[3];
		String[] temp = new String[3];
		temp = str.split(",");
		// temp = {김철수/87    이만수/42       이영희/95}
		for (int i = 0; i < temp.length; i++) {
			String[] temp2 = temp[i].split("/"); // for문이 반복할때마다 초기화댐
							//temp[0] = {김철수/87}
							//temp[1] = {이만수/42}
							//temp[2] = {이영희/95}
			
			//temp2 = {김철수     87} 0 번째 반복문에서 temp2 값 초기화
			//temp2 = {이만수     42} 1 번째 반복문에서 temp2 값 초기화
			//temp2 = {이영희     95} 2 번째 반복문에서 temp2 값 초기화
			
			name[i] = temp2[0]; // i=1 번째의 temp2 의 값 [ 김철수 , 87 ] 여기서 name 값인 0 입력
			score[i] = Integer.parseInt(temp2[1]);
			
		}
		
		System.out.print("name : " );
		for (int i = 0; i < name.length; i++) {
			System.out.print(name[i] + " ");
		}
		
		System.out.println();
		
		System.out.print("score : " );
		for (int i = 0; i < score.length; i++) {
			System.out.print(score[i] + " ");
		}
	}

}
