package step06_01.classObject;

/*
 
 	# 싱글턴 디자인 패턴 (Singleton Design Pattern) 
 
	  - 객체를 1번만 생성하고 싶을 때 사용하는 기법
	  
	  - 싱글턴 패턴을 구현하는 방법
	  
	    1) private 기본 생성자를 만든다.
	    2) 내부에서 static으로 자기자신의 인스턴스를 생성한다. (핵심)
		3) instance를 반환할 getter를 만들어준다.	  
  
*/
class SingleTonTest{
	// 1) private 기본 생성자를 만든다.
	private SingleTonTest(){}
	
	// 2) 내부에서 static으로 자기자신의 인스턴스를 생성한다. (핵심)
	// static SingleTonTest instance = new SingleTonTest();
	
	// 3) instance를 반환할 getter를 만들어준다.
	private static SingleTonTest instance = new SingleTonTest();
	public static SingleTonTest getInstance() {
		return instance;
	}
	
	String testVar = "테스트변수";
	
	
	void testMethod() {
		System.out.println("테스트 메서드");
	}
}


class NormalClass{
	
}

public class ClassEx17 {

	public static void main(String[] args) {
		
		System.out.println(new NormalClass()); // ㄱ
		System.out.println(new NormalClass()); // ㄱ
		System.out.println(new NormalClass()); // 3개 다 다른 객체

		System.out.println("\n==============\n");
		
// 		private이 아닐때
//		System.out.println(SingleTonTest.instance); // ㄱ
//		System.out.println(SingleTonTest.instance);	// ㄱ
//		System.out.println(SingleTonTest.instance); // 3개가 다 똑같은 객체(SingleTon)
//		
//		System.out.println("\n==============\n");
//		
//		System.out.println(SingleTonTest.instance.testVar);
//		SingleTonTest.instance.testMethod();
// 		싱글톤 클래스 사용방식은 일반클래스 사용방식과 다르다.
// 		new SingleTonTest(); // 외부에서 객체 생성을 하지못하게 private
		
//		private일때
		System.out.println(SingleTonTest.getInstance()); // 같은객체
		System.out.println(SingleTonTest.getInstance()); // 같은객체
		System.out.println(SingleTonTest.getInstance()); // 같은객체
		System.out.println();
		
		// 싱글턴클래스.getInstance().변수명
		System.out.println(SingleTonTest.getInstance().testVar);
		
		// 싱글턴클래스.getInstance().메서드명();
		SingleTonTest.getInstance().testMethod();
		
		
	}

}
