package step08_03.inheritance;

/*

	 # this , super
	
	 - this : 자신의 객체
	   super : 부모클래스의 객체
	 
	 - this() : 자신의 생성자
	   super() : 부모클래스의 생성자
	 
	 - this.testMethod() : 자신의 메서드 호출
	   testMethod()		: 자신의 메서드 호출
	   super.testMethod() : 부모의 메서드 호출

*/

class Parent {
	
	Parent() {
		this("무명" , -1);
		System.out.println("(P-기본) 부모클래스의 기본생성자 실행");
	}
	
	// 생성자 오버로딩
	Parent(String name , int age) { 
		System.out.println("(P-추가) 부모클래스의 추가생성자 실행");
	}
	
	

	String name = "parent";
	int age = 70;
	
	void testMethod() {
		System.out.println("(P)부모클래스의 테스트 메서드");
	}
	
}

class Child extends Parent {
	
	Child() {
		super(); // 부모클래스의 기본생성자를 실행(기본적으로 생략되어 있다.)
		// super("익명" , 0); // 부모클래스의 추가생성자를 실행
		System.out.println("(C-기본) 자녀클래스의 기본생성자 실행");
	}
	
	Child(String name , int age) {
		this();
//		super();
//		super("어나니머스" , -1);
		System.out.println("(C-추가) 자녀클래스의 추가생성자 실행");
	}
	
	String name = "child";
	int age = 40;
	
	void testMethod() {
		System.out.println("(C)자녀클래스의 테스트 메서드");
	}
	
	void printData() {
		System.out.println(super.name); // 부모클래스의 변수
		System.out.println(super.age);  // 부모클래스의 변수
		System.out.println();
		System.out.println(this.name);  // 자녀클래스의 변수
		System.out.println(this.age);   // 자녀클래스의 변수
		//System.out.println(name); 	// 자녀클래스의 변수(this키워드는 생략할 수 있다.)
		//System.out.println(age); 		// 자녀클래스의 변수(this키워드는 생략할 수 있다.)
		System.out.println();
		
		super.testMethod(); // 부모클래스의 testMethod호출
		this.testMethod();	// 자녀클래스의 testMethod호출
		testMethod();		// 자녀클래스의 testMethod호출 (this는 보통 생략한다.)		
	}

}

public class InheritanceEx03 {

	public static void main(String[] args) {
		System.out.println("new Parent()");
		new Parent();
		System.out.println();
		
		System.out.println("new Parent(\"제임스고슬링\" , 70);");
		new Parent("제임스고슬링" , 70);
		System.out.println();
	
		System.out.println("new child()");
		new Child();
		System.out.println();
	
		System.out.println("new Child(\"제임스고슬링 주니어\",30);");
		new Child("제임스고슬링 주니어",30);
		System.out.println();
		//Child child = new Child();
		//child.printData();
		
	}

}
