package com.csu;

import java.util.Scanner;

public class RecursionProduct {
	
	

	public static void main(String[] args) {
		
		int[] intArray = new int[5];
		Scanner sc = new Scanner(System.in);
		int index = 0;
		
		do {
			System.out.println("Please enter an integer:");
			if(sc.hasNextInt()) {
				int entry = sc.nextInt();
				intArray[index] = entry;
				index++;
			}else {
				sc.next();
				System.out.println("Your entry was not an integer.");
			}
		}while(index < intArray.length);
		
		int result = recursiveProduct(intArray, 0);
		
		System.out.println("The result is: "+ result);
	
	}
	
	private static int recursiveProduct(int[] intArray, int index) {
		if(index == intArray.length) {
			return 1;
		}
		int value = intArray[index];
		return value * recursiveProduct(intArray, index + 1);
	}

}
