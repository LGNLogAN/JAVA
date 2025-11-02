package step03_01.arrayAdvanced;

import java.util.Iterator;
import java.util.Scanner;

/*
 *	# 관리비
*/

public class ArrayEx40_문제연습 {

	public static void main(String[] args) {
		int managementTax = 0;
		int[][] apt = {
				{101, 102, 103},	
				{201, 202, 203},	
				{301, 302, 303}	
			};
			
		int[][] pay = {
			{1000, 2100, 1300},	
			{4100, 2000, 1000},	
			{3000, 1600,  800}
		};
			
		// 문제 1) 각층별 관리비 합 출력
		// 정답 1) 4400, 7100, 5400
		
		for (int i = 0; i < apt.length; i++) {
			for (int j = 0; j < pay.length; j++) {
				managementTax += pay[i][j];
			}
			System.out.print(managementTax + " ");
			managementTax = 0;
		}
		System.out.println();
		
		// 문제 2) 호를 입력하면 관리비 출력
		// 예   2) 입력 : 202	관리비 출력 : 2000
		
		Scanner scan = new Scanner(System.in);
		System.out.println("몇호의 관리비를 조회하시겠습니까 ?");
		int roomNumber = scan.nextInt();
		for (int i = 0; i < apt.length; i++) {
			for (int j = 0; j < pay.length; j++) {
				if( roomNumber == apt[i][j] ) {
					System.out.println("입력 : " + roomNumber + " 관리비 : " + pay[i][j] + "원");
				}
			}
		}
		System.out.println();
		// 문제 3) 관리비가 가장 많이 나온 집, 적게 나온 집 출력
		// 정답 3) 가장 많이 나온 집(201), 가장 적게 나온 집(303)
		
		int maxManagementTax = 0;
		int minManagementTax = pay[0][0];
		for (int i = 0; i < apt.length; i++) {
			for (int j = 0; j < pay.length; j++) {
				
				if( maxManagementTax <= pay[i][j] ) {
					
					maxManagementTax = pay[i][j];
					
				}
				
				if( minManagementTax >= pay[i][j]) {
					
					minManagementTax = pay[i][j];
					
				}
			}
		}
		System.out.println();
		for (int i = 0; i < apt.length; i++) {
			for (int j = 0; j < pay.length; j++) {
				if(maxManagementTax == pay[i][j]) {
					System.out.print("가장 많이 나온 집 ( "+apt[i][j]+" ) ");
				}
				
				if(minManagementTax == pay[i][j]) {
					System.out.print("가장 적게 나온 집 ( "+apt[i][j]+ " )");
				}
			}
		}
		System.out.println();
		System.out.println();
		// 문제 4) 호 2개를 입력하면 관리비 교체
		int j1 = 0;
		int j2 = 0;
		
		int i1 = 0;
		int i2 = 0;
		for(int i = 0; i < pay.length; i++) {
			for(int j = 0; j < pay[i].length; j++) {
				System.out.print(pay[i][j] + " ");
			}
			System.out.println();
		}
		
		System.out.println();
		
		System.out.print("첫 번째 호수를 입력하세요 : ");
		int firstRoom = scan.nextInt();
		System.out.print("두 번째 호수를 입력하세요 : ");
		int secondRoom = scan.nextInt();
		
		for (int i = 0; i < apt.length; i++) {
			for (int j = 0; j < pay.length; j++) {
				if(firstRoom == apt[i][j]) {
					j1 = i;
					j2 = j;
				}
				if(secondRoom == apt[i][j]) {
					i1 = i;
					i2 = j;
				}
			}
		}
		int temp[][] = pay;
		int temp2 = temp[j1][j2];
		pay[j1][j2] = temp[i1][i2];
		pay[i1][i2] = temp2;
		
		System.out.println();
		
		for(int i = 0; i < pay.length; i++) {
			for(int j = 0; j < pay[i].length; j++) {
				System.out.print(pay[i][j] + " ");
			}
			System.out.println();
		}
	}

}
