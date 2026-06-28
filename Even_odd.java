package com.devayanee;

import java.util.Scanner;

public class Even_odd {
		public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("enter a number");
		int num = scanner.nextInt();
			if(num % 2 == 0) {
				System.out.println("even number");
		}else {
			System.out.println("odd number");
	}
		scanner.close();
		}
	}


