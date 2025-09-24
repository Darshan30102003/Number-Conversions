package com.conversion;

import java.util.Scanner;

public class DecimalToOctal {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the decimal Number");
	int dec=sc.nextInt();
	String oct="";
	do {
		int r=dec%8;
		oct=r+oct;
		dec=dec/8;
	}while(dec!=0);
	System.out.println(oct);
}
}
