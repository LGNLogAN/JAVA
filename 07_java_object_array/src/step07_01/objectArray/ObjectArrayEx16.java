package step07_01.objectArray;

import java.util.ArrayList;

/*

	# 제네릭(Generic)
	
	- 클래스 내부에서 사용하는 데이터의 타입(Type)을 
	  클래스의 인스턴스를 생성할 때 결정하는 것을 의미한다.
	  
	- 객체의 타입을 컴파일 시점에 체크하기 때문에 
	  타입 안정성을 높이고 형 변환의 번거로움을 줄일 수 있다.

*/

class Employee {}
class Manager {}
class Boss {}

class GenericEx<T> {
	
	// Boss[] bossList = new Boss[3];
	// Manager[] managerList = new Manager[3];
	// Employee[] employeeList = new Employee[3];
	
	Object[] objectList = new Object[3];
	int i = 0;
	
	void add(T data) {
		objectList[i] = data;
	}
	
	Object get(int i) {
		return objectList[i];
	}
	
	
} 



public class ObjectArrayEx16 {

	public static void main(String[] args) {

		GenericEx<Boss> bossList = new GenericEx<Boss>();
		
		bossList.add(new Boss());
		//managerList.add(new Manager());
		//employeeList.add(new Employee());
		System.out.println(bossList.get(0));
		
		GenericEx<Manager> managerList = new GenericEx<Manager>();
		
		//bossList.add(new Boss());
		managerList.add(new Manager());
		//employeeList.add(new Employee());
		System.out.println(bossList.get(0));
		
		GenericEx<Employee> employeeList = new GenericEx<Employee>();
		
		// bossList.add(new Boss());
		// managerList.add(new Manager());
		employeeList.add(new Employee());
		System.out.println(bossList.get(0));
	}

}
