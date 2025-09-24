package com.conversion;

import java.util.Scanner;

public class OctalToDecimal {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the Octal number");
	int oct=sc.nextInt();
	int dec=0,pw=1;
	do {
		int r=oct%10;
		dec=dec+r*pw;
		pw=pw*8;
		oct=oct/10;
	}while(oct!=0);
	System.out.println(dec);
}
}
