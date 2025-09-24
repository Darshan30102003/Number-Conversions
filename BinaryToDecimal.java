package com.conversion;

import java.util.Scanner;

public class BinaryToDecimal {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the binary number");
	int bin=sc.nextInt();
	int dec=0,pw=1;
	do {
		int r=bin%10;
		dec=dec+r*pw;
		pw=pw*2;
		bin=bin/10;
	}while(bin!=0);
	System.out.println("Decimal Number is: "+dec);
}
}
