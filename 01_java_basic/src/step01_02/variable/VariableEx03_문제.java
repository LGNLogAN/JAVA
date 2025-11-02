package step01_02.variable;

public class VariableEx03_문제 {

	public static void main(String[] args) {
		
		//예) 현금이 10000원있다. 2800원짜리 과자 구입 후, 잔돈 출력
		
		int cash = 10000;
		int snack = 2800;
		int change = cash - snack;
		System.out.println("잔돈 = " + change + "원");
		
		//문제1) 프리랜서의 세율은 3.3%이다. 월급이 2000000원일때 세금을 출력
		double tax = 0.033;
		int money = 2000000;
		System.out.println(Math.round(tax*money)+"원");
		
		//문제2) 시험점수를 100, 88, 92점 을 받았다. 평균은?
		int subjectScoreMath = 100;
		int subjectScoreKorean = 88;
		int subjectScoreEnglish = 92;
		
		System.out.println((subjectScoreEnglish+subjectScoreKorean+subjectScoreMath)/3 +"점");
		//문제3) 밑변이 3이고 높이가 7인 삼각형 넓이 출력 (삼각형의 넓이 구하는 공식 : 밑변 * 높이 / 2)
		int underStatement = 3;
		int height = 7;
		
		System.out.println((underStatement*height)/2.0);
		//문제4) 100초를 1분 40초로 출력
		int oneHundredSeconds = 100;
		int minute = oneHundredSeconds/60;
		int second = oneHundredSeconds%60;
		
		System.out.println(minute + "분" + second + "초");
		//문제5) 800원에서 500원짜리 개수 , 100원짜리 개수
		int palBackWon = 800;
		int oBackWon = 500;
		//정답5) 500원의 개수 = 1개
		//       100원의 개수 = 3개 


	}

}
