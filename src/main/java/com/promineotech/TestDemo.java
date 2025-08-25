package com.promineotech;

import java.util.Random;

public class TestDemo {
	
	// adds two numbers together but only if both numbers are positive, otherwise will throw an exception
	public int addPositive(int a, int b) {
		if (a > 0 && b > 0) {
			return a + b;
		} else {
			throw new IllegalArgumentException("Both parameters must be positive!");
		}
	}
	
	// defines method that takes 2 integers a & b, returns integer as result
	public int multiplyPositive(int a, int b) {
		// if condition is true (0 or negative number), method stops and throws exception
		if (a <= 0 || b <= 0) { 
			throw new IllegalArgumentException("Both numbers must be positive!"); 
		} 
		// if both numbers are positive, the program skips the 'if' block then multiplies the 2 numbers and returns result
		return a * b; 
	}
	
	// method obtains a random integer between 1 and 10  and returns the square of that number
	public int randomNumberSquared() {
		int randomValue = getRandomInt();
		return randomValue * randomValue;
	}
	
	 // method returns random integer between 1 and 10; random number generator
		int getRandomInt() {
			Random random = new Random();
			return random.nextInt(10) + 1 ;
		}
	

}
