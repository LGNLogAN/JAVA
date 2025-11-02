package step06_01.classObject;


// this : 객체 ( 오브젝트 , 인스턴스 ) 자신

class Zealot{
	int shield = 60;
	int hp     = 100;
	void showStatus() {
		System.out.println("this : " + this);
		System.out.println("shield : " + this.shield); // this 키워드는 생략이 가능하다.
		System.out.println("hp : " + this.hp);		   //
		System.out.println();
	}
}
public class ClassEx15 {
	public static void main(String[] args) {
		Zealot z1 = new Zealot();   
		System.out.println("z1 : " + z1);
		z1.shield = 0;
		z1.showStatus();
		
		Zealot z2 = new Zealot();
		System.out.println("z2 : " + z2);
		z2.shield = 1;
		z2.hp= 1;
		z2.showStatus();
		
		Zealot z3 = new Zealot();
		System.out.println("z3 : " + z3);
		z3.showStatus();
	}
	
}
