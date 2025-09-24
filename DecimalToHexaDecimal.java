package com.conversion;

import java.util.Scanner;

public class DecimalToHexaDecimal {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the Decimal number");
	int dec=sc.nextInt();
	String hex="";
	do {
		int r=dec%16;
		if(r<10)
			hex=r+hex;
		else
			hex=(char) (r+55)+hex;
		dec=dec/16;
	}while(dec!=0);
	System.out.println(hex);
}
}
