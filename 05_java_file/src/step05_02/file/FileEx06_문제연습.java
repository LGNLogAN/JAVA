package step05_02.file;
import java.io.*;

// 파일 로드하기 : 연습문제2

public class FileEx06_문제연습 {

	public static void main(String[] args) {
		
		// 4번 연습문제에서 작성된 텍스트파일을 읽어들여와 아래 배열에 저장하시오.
		
		String[] names = new String[3];			// momk , megait , github
		String[] pws   = new String[3];			// 1111 , 2222   , 3333
		int[] moneys   = new int[3];			// 20000, 30000 , 40000
		
		String fileName = "fileTest02.txt";
		
		File file = new File(fileName);
		FileReader fr = null;
		BufferedReader br = null;
		int i=0;
		
		if(file.exists()) {
			try {
				fr = new FileReader(file);
				br = new BufferedReader(fr);
				
				
				while(true) {
					String data = br.readLine();
					
					if(data == null) { // 이 코드가 파일의 데이터가 끝나면 반복문을 끝나게해줌
						break;
					}
					
					String[] temp = data.split("/");
					names[i] = temp[0];
					pws[i] = temp[1];
					moneys[i] = Integer.parseInt(temp[2]);
					
					i++;
					
					
				}
				
				
				
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		
		
	}

}
