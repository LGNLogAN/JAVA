package step08_02.encapsulation;

/*
 
 	# Getter & Setter
  
	   - 캡슐화는 객체의 데이터를 외부에서 직접 접근하는 것을 제한하여 객체의 상태를 보호하고
	     객체와 상호작용하는 방식을 제어하는 객체 지향 프로그래밍의 핵심 원칙 중 하나이다.
		 Getter와 Setter 메서드를 통해 이를 구현할 수 있다.

*/

	class Unit{
		
		private String name;
		private int hp;
		
		// private 변수를 외부로 반환하는 메서드 getter
		// 변수명 앞에 get을 추가하여 메서드 이름을 작성한다.
			
		// private 변수를 외부에서 수정하는 메서드 setter
		// 변수명 앞에 set을 추가하여 메서드 이름을 작성한다.
		
		
		
		public String getName() {
			return name;
		}
		
		public int getHp() {
			return hp;
		}
		
		public void setName(String name) {
			this.name = name;
		}
		
		public void setHp(int hp) {
			this.hp = hp;
		}
		
		
	}
	
	




public class EncapsulationEx02 {

	public static void main(String[] args) {

		Unit unit = new Unit();
		
		// setter를 사용하여 private 필드 수정
		
		//unit.name = "tank";
		//unit.hp   = 100;
		
		unit.setName("tank");
		unit.setHp(100);
		
		
		// getter를 사용하여 private필드 반환
		
		//System.out.println(unit.name);
		//System.out.println(unit.hp);
		
		System.out.println(unit.getName());
		System.out.println(unit.getHp());
		System.out.println();
		
		
		ProductDTO productDTO = new ProductDTO();
		//productDTO.productId = "0x001";
		//productDTO.productNm = "기계식키보드";
		
		productDTO.setProductId("0x001");
		productDTO.setProductNm("기계식키보드");
		productDTO.setPrice(45000);
		productDTO.setBrandId("b1");
		productDTO.setBrandNm("로지텍");
		
		
		System.out.println(productDTO.getProductId());
		System.out.println(productDTO.getProductNm());
		System.out.println(productDTO.getPrice());
		System.out.println(productDTO.getBrandId());
		System.out.println(productDTO.getBrandNm());
		
	}
}
