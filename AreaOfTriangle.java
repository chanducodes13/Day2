package com.codegnan.javafundamentals;

import java.util.Scanner;

public class AreaOfTriangle {

	public static void main(String[] args) {
		Scanner Scanner=new Scanner(System.in);
		System.out.println("Enter length");
		int length=Scanner.nextInt();
		System.out.println("Enter height");
		int height=Scanner.nextInt();
		double area=0.5*length*height;
		System.out.println("The area of Triangle is:"+area);
		Scanner.close();
	}

}
