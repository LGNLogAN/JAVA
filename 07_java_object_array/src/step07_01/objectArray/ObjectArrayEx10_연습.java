package step07_01.objectArray;

import java.util.ArrayList;
/*
 * 1 부터 100까지 ArrayList 에 저장하고 ArrayList를 활용해 1부터 100까지 더하기
 * 
 * 1 부터 N 까지의 소수를 구하기 ArrayList 활용
 */
class Operator{
	void oneAndHundredSum() {
		int temp = 0;
		ArrayList<Integer> li = new ArrayList<Integer>();
		
		for( int i = 1; i < 101; i++ ) {
			li.add(i);
		}
		
		for( int i = 0; i < li.size(); i++ ) {
			temp += li.get(i);
		}
		
		System.out.println(temp);
	}
	
	void demical(int firstNumber) {
		ArrayList<Integer> li = new ArrayList<Integer>();
		ArrayList<Integer> res = new ArrayList<Integer>();
		
		for( int i=2; i < firstNumber; i++ ) {
			li.add(i);
		}
		
		for (int i = 0; i < li.size(); i++) {
			if ( li.get(i) %) // 1 ~ N 까지의 소수 구하는 알고리즘 이해 필요
		}
	}
}

public class ObjectArrayEx10_연습 {
	public static void main(String[] args) {
		Operator op = new Operator();
		
		op.oneAndHundredSum();
	}
}
