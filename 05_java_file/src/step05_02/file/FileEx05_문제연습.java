package step05_02.file;

import java.io.*;

// 파일 로드하기 : 연습문제1
public class FileEx05_문제연습 {

	public static void main(String[] args) {
		
		// 3번 연습문제에서 작성된 텍스트파일을 읽어들여와 아래 배열에 저장하시오.
		
		String[] names = new String[3]; // 김철수 , 이만수 , 이영희
		int[] ages = new int[3];		//  20 , 30 , 40
		
		String fileName = "fileTest01.txt";
		
		
		File file = new File(fileName);
		FileReader fr = null;
		BufferedReader br = null;
		
		
		if(file.exists()) {
			try {
				fr = new FileReader(file);
				br = new BufferedReader(fr);
				
				String data = br.readLine();
				String[] temp = data.split(",");
				
				for (int i = 0; i < temp.length; i++) {
					String[] temp2 = temp[i].split("/");
					names[i] = temp2[0];
					ages[i] = Integer.parseInt(temp2[1]);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}finally {
				if( br != null ) {try { br.close(); } catch (Exception e2) { e2.printStackTrace(); }}
				if( fr != null ) {try { fr.close(); } catch (Exception e2) { e2.printStackTrace(); }}
			}
		}
		
		for (int i = 0; i < names.length; i++) {
			System.out.print(names[i] + " ");
		}
		System.out.println();
		for (int i = 0; i < ages.length; i++) {
			System.out.print(ages[i] + " ");
		}
		
		
	}

}
