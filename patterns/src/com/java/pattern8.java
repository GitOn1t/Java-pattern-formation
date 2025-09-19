package com.java;

public class pattern8 {
	public static void main(String[] args) {
		int k=0;
		for(int i=1; i<=5;i++) {
			for(int s=1;s<=5-i;s++) {
				System.out.print(" ");	
			}
//			for(int j=1;j<=2*i-1;j++) {
//				System.out.print("*");
//			}
			for(int j=1;j<=i+k;j++) {
				System.out.print("*");
			}
			k++;
			System.out.println();
		}
	}

}
