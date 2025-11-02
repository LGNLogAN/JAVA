package step09_01.atm_v1;

public class UserManager {
	
	User[] user = null;
	int userCount = 0;
	
	void printAllUser() {
		for(int i = 0; i < userCount; i++) {
			user[i].printAccount();
		}
	}
	
	
	void addUser() {
		
		if (userCount == 0) { // 처음 아이디 생성자
			
			user = new User[1];
			
			System.out.print("[가입] 아이디를 입력하세요 : ");
			String id = ATM.scan.next();
			
			user[userCount] = new User();
			user[userCount].id = id;
			System.out.println("[메시지] ID : '" + id+ "' 가입 되었습니다.\n");
			userCount++;
			
			
		}
		else {
			
			System.out.print("[가입] 아이디를 입력하세요 : ");
			String id = ATM.scan.next();
			
			boolean isDuple = false;
			for (int i = 0; i < userCount; i++) { // 아이디 중복 검사
				if (user[i].id.equals(id)) {
					isDuple = true;
				}
			}
			
			if (!isDuple) {
				
				User[] temp = user; // 기존 user 데이터 temp에 저장
				user = new User[userCount + 1]; // user의 어레이추가 & 초기화
				for(int i = 0; i < userCount; i++) { // 유저수에 따라 반복
					user[i] = temp[i]; // 기존 user 데이터를 저장한 temp에 있는걸 새로운 user 리스트에 복원ㅁ
				}
				temp = null; // 재사용을 위해 초기화
				
				user[userCount] = new User(); 
				user[userCount].id = id;
				System.out.println("[메시지] ID : '" + id+ "' 가입 되었습니다.\n");
				userCount++;
				
			}
			else { // isDuple 이 True 일 경우 여기로 내려오게댐
				System.out.println("[메시지] '"+ id + "'은 이미 가입된 아이디 입니다.\n");
			}
			
		}
		
	}
	
	
	User getUser(int idx) {
		return user[idx];
	}
	
	
	
	int logUser() { // 로그인 선택시 실행되는 메서드
		
		int identifier = -1;
		System.out.print("[입력] 아이디를 입력하세요 : ");
		String name = ATM.scan.next();
		for (int i = 0; i < userCount; i++) {
			if (name.equals(user[i].id)) { // 리스트에서 아이디가 존재하면 -1 이 아닌 값을 대입한다.
				identifier = i;
				System.out.println("[" + user[identifier].id + "] 님 로그인.\n");
			}
		}
		
		return identifier; // identifier 값이 -1 로 리턴을 하면 로그인 실패
		
	}
	
	
	void leave() {
		
		System.out.print("[입력] 탈퇴할 아이디를 입력하세요 : ");
		String name = ATM.scan.next();
		int identifier = -1;
		for (int i = 0; i < userCount; i++) { // 리스트에서 동일한 아이디 찾기
			if (name.equals(user[i].id)) {
				identifier = i;			// 식별자에 위치 저장
			}
		}
		
		if(identifier == -1) { // 못찾을경우
			System.out.println("[메시지] 아이디를 다시 확인하세요.");
			return;
		}
		
		System.out.println("ID : '" + user[identifier].id + "' 가 탈퇴되었습니다.");
		
		User[] temp = user;
		user = new User[userCount - 1];
		
		for(int i = 0; i < identifier; i++) { // 삭제되는 아이디 위치전까지 저장
			user[i] = temp[i];
		}
		for(int i =identifier; i < userCount-1; i++) { // 삭제되는 아이디 위치 부터 끝까지 저장
			user[i] =temp[i + 1]; // i+1가 없으면 삭제되는 아이디가 저장돼버림
		}
		
		userCount--;
		
	}
	
}
