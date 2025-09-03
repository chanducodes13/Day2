package com.codegnan.javafundamentals;

import java.util.Scanner;

public class AreaOfCircle {

	public static void main(String[] args) {
		Scanner Scanner=new Scanner(System.in);
		System.out.println("enter radius");
		int radius=Scanner.nextInt();
		double area=3.14*radius*radius;
		System.out.println("Area of circle is:"+area);
        Scanner.close();
	}

}
