package com.whileloop;

import java.util.Scanner;

public class Guess {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("guess the number");
		 int i=sc.nextInt();
		while(i>100) {
			System.out.println("guess the number");
			i=sc.nextInt();
		}if(i>=1 && i<=100) {
			System.out.println("correct guess");
			sc.close();
		}

	}

}
