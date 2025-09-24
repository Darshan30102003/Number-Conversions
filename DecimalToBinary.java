package com.conversion;

import java.util.Scanner;

public class DecimalToBinary {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the decimal Number");
		int dec=sc.nextInt();
		String bin="";
		do {
			int r=dec%2;
			bin=r+bin;
			dec=dec/2;
		}while(dec!=0);
	    System.out.println("Binary Number is "+bin);
	}
}
