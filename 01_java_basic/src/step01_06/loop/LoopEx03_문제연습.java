package step01_06.loop;

//# 반복문 기본문제[2단계]

public class LoopEx03_문제연습 {

	public static void main(String[] args) {
		int i = 1;
		int sum = 0;
		int cnt = 0;
		int inp = 1;
		int sum2 = 0;
		// 문제1) 1~10까지 반복해 3미만 7이상만 출력
		while(i<=10) {
			if(i<3 || i>=7) {
				System.out.println(i);
				sum+=i;
				cnt++;
			}
			i++;
		}
		// 정답1) 1 2 7 8 9 10
		
		// 문제2) 문제1의 조건에 맞는 수들의 합 출력
		System.out.println(sum);
		// 정답2) 37
		
		// 문제3) 문제1의 조건에 맞는 수들의 개수 출력
		System.out.println(cnt);
		// 정답3) 6
		
		// 문제4) 1~5까지의 합 출력
		while (inp<=5) {
			sum2+=inp;
			inp++;
		}
		System.out.println(sum2);
		// 정답4) 15

	}

}
