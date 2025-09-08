package com.codegnan.controlstatements;

import java.util.Scanner;

public class FibonaciiNum {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter digit");
		int n=sc.nextInt();
		int first=0,second=1;
		System.out.println("enter digit");
		for(int i=0;i<n;i++) {
			System.out.println(first);
			int next=first+second;
			first=second;
			second=next;
		}
		sc.close();
		
	}

}
