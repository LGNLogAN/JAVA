package step05_02.file;

import java.io.FileWriter;
import java.io.IOException;

// 파일 입력 (File Input)

public class FileEx01 {

	public static void main(String[] args) {
		
		// 파일이 생성되는 기본적인 위치는 현재 자바파일과 같은 프로젝트 폴더이다.(위치변경가능)
		// 소스를 실행한 후 프로젝트를 선택 한 뒤 F5(Refresh)를 누르면 생성된 파일을 확인할 수 있다.
		FileWriter fw = null;
		
		String fileName = "ex01.txt";
		try {  // 파일 입출력은 try , catch구문 없이 사용하지 못하도록 강제성을 부여해 놓았다.
			
			fw = new FileWriter(fileName);
			
			
			
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}finally {
			try { fw.close(); } catch ( IOException e ) { e.printStackTrace(); }
		}

		
	}

}


