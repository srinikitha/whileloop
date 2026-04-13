package com.whileloop;

import java.util.Scanner;

public class Bankaccount1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int balance=1000;
		
		while(true) {
			System.out.println("deposit");
			System.out.println("withdraw");
			System.out.println("check your balance");
		System.out.println("select an action:");
			String action=sc.nextLine();
		if(action.equals("deposit")) {
			System.out.println("Deposit the money");
			int Deposit=sc.nextInt();
			sc.nextLine();
			balance=balance+Deposit;
			
		}else if(action.equals("withdraw")) {
			System.out.println("Withdraw the money");
			int Withdraw=sc.nextInt();
			sc.nextLine();
			balance=balance-Withdraw;
			
		}else if(action.equals("balance")) {
			System.out.println(balance);
		}else if(action.equals("exit")){
			System.out.println("exiting");
			break;
		}
		}
		}
	}


