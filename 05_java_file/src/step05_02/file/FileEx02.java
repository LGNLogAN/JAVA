package step05_02.file;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

// 파일 출력 (File Output) , 로드 , 불러오기

public class FileEx02 {

	public static void main(String[] args) {

		String fileName = "ex01.txt";
		
		File file = new File(fileName); 	// 파일 객체 생성
		FileReader fr =	null;				// 파일을 읽어오는 객체 생성
		BufferedReader br = null; 			// 텍스트를 읽어오는 객체 생성
		
		// exists() : 파일이 존재하면 true 를 반환하고 없으면 false를 반환한다.
		if(file.exists()) {
					
			try {
				
				fr = new FileReader(file);
				br = new BufferedReader(fr);
				
				String data = br.readLine(); // readLine(); 한 줄(Line)의 데이터를 읽어온다
				System.out.println(data);
				System.out.println(br.readLine());
				
				while(true) {
					data = br.readLine();
					if(data == null) { 		// 읽어올 텍스트가 없으면 null 을 반환합니다
						break;
					}
					System.out.println(data);
				}
				
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				// 나중에 생성한 객체를 먼저 close한다.
				if(br != null) try {br.close();} catch (IOException e) {e.printStackTrace();}
				if(fr != null) try {fr.close();} catch (IOException e) {e.printStackTrace();}
			}
			
		}
		
		
	}

}
