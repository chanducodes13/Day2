package com.codegnan.javafundamentals;

import java.util.Scanner;

public class AreaOfSquare {

	public static void main(String[] args) {
		Scanner Scanner = new Scanner(System.in);
				System.out.println("Enter length");
				int length=Scanner.nextInt();
				int area = length*length;
				System.out.println("Area of square:"+area);
				Scanner.close();
				
	}

}
