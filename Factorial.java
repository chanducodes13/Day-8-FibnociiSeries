package com.codegnan.controlstatements;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number:");
		int number = sc.nextInt();
		long res=1;
		for(int i=1;i<=number;i++) {
		res=res*i;
		}
		System.out.println(res);
		sc.close();
	}

}
