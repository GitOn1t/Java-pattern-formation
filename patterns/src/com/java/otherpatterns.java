package com.java;

import java.util.Iterator;

public class otherpatterns {
//	public static void main(String[] args) {
//		char ch='a';
//		for(int i=1;i<=4;i++) {
//			for(int j=1;j<=i;j++) {
//				System.out.print(ch +" ");
//				ch++;
//			}
//			
//			System.out.println();
//			
//			
//		}
//-----------------------------------------------------------------------------------
//	public static void main(String[] args) {
//		for(char i='a';i<='d';i++) {
//			for(char j='a';j<=i;j++) {
//				System.out.print(j+" ");
//			}
//			System.out.println("");
//			
//		}
//	}
//	-----------------------------------------------------------------------------------------------
	
	public static void main(String[] args) {
		for(int i =1; i<=4;i++) {
			for(int s=1;s<=i-1;s++) {
				System.out.print(" ");
			}
			for(int j=1;j<=4-i+1;j++) {
				System.out.print("*");
			}
			System.out.println("");
		}
	}
	

	}


