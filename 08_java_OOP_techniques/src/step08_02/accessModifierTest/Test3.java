package step08_02.accessModifierTest;

import step08_02.encapsulation.EncapsulationEx03;

public class Test3 {

	EncapsulationEx03 object = new EncapsulationEx03();
	
	void test() {

		System.out.println(object.publicV);  	// 같은 프로젝트 이므로 접근 가능
		System.out.println(object.defaultV); 	// (불가능)같은 패키지가 아니므로 접근 불가능
		System.out.println(object.protectedV); 	// (불가능) 상속관계가 아니므로 접근 불가능
		System.out.println(object.privateV);   	// (불가능)같은 클래스 내부가 아니므로 접근 불가능
		
		object.publicM();		// 같은 프로젝트 이므로 접근 가능
		object.defaultM();		// (불가능)같은 패키지가 아니므로 접근 불가능
		object.protectedM();    // (불가능) 상속관계가 아니므로 접근 불가능
		object.privateM();   	// (불가능)같은 클래스 내부가 아니므로 접근 불가능
		
	}
	
}
