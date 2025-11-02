package step08_02.accessModifierTest;

import step08_02.encapsulation.EncapsulationEx03;

public class Test2 extends EncapsulationEx03{

	void test() {

		System.out.println(publicV);  	// 같은 프로젝트 이므로 접근 가능
		//System.out.println(defaultV); 	// (불가능) 같은 패키지 아니므로 접근 가능
		System.out.println(protectedV); // 상속관계 이므로 접근 가능
		//System.out.println(privateV);   // (불가능)같은 클래스 내부가 아니므로 접근 불가능
		
		publicM();		// 같은 프로젝트 이므로 접근 가능
		//defaultM();		// 같은 패키지 이므로 접근 가능
		protectedM();  // 상속관계 이므로 접근 가능
		//privateM();    // (불가능)같은 클래스 내부가 아니므로 접근 불가능
		
	}
}
