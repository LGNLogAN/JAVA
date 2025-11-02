package step01_06.loop;

public class LoopEx02_연습 {
	public static void main(String[] args) {
	
		
		int i = 1;
		int score = 0;
		while(i<=10000) {
			if(i%7==0) {
				score++;
			}
			i++;
		}
		
		System.out.println(score);
		
		
		
	}
}
