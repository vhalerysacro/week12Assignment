package com.promineotech;

//imports
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.doReturn;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Test;

class TestDemoJUnitTest {
	private TestDemo testDemo;
	// runs before each test
	@BeforeEach
	void setUp() throws Exception {
		testDemo = new TestDemo();
	}
	
	

	// parameterized test for the addPositive method and uses multiple sets of inputs to test both valid and invalid cases
	@ParameterizedTest
	@MethodSource("com.promineotech.TestDemoJUnitTest#argumentsForAddPositive")
	void assertThatTwoPositiveNumbersAreAddedCorrectly(int a, int b, int expected, boolean expectException) {
		// if no exception is expected, check that the sum is correct
		if(!expectException) {
			assertThat(testDemo.addPositive(a, b)).isEqualTo(expected);
			
		// otherwise check that an IllegalArgumentEception is thrown
		} else {
			assertThatThrownBy(() -> testDemo.addPositive(a, b))
			.isInstanceOf(IllegalArgumentException.class);
		}
		
	}
	
	// test data for method addPositive
	static Stream<Arguments> argumentsForAddPositive() {
		return Stream.of(
				arguments(1, 2, 3, false),
				arguments(5, 7, 12, false),
				arguments(0, 5, 0, true),
				arguments(-1, 5, 0, true),
				arguments(10, 15, 25, false),
				arguments(3, -4, 0, true),
				arguments(0, 0, 0, true)
			);
	}
	
	// test annotation to tell JUnit that method attached is a test case for addPostive and should be executed
	@Test
	void assertThatPairsOfPositiveNumbersAreAddedCorrectly() {
		 // statement that checks if something is true, calls addPositive with (a, b) numbers then verifies the test if result is equal to (expected)
		assertThat(testDemo.addPositive(4, 5)).isEqualTo(9);
		assertThat(testDemo.addPositive(40, 50)).isEqualTo(90);
		assertThat(testDemo.addPositive(1, 2)).isEqualTo(3);
		assertThat(testDemo.addPositive(10, 15)).isEqualTo(25);
	} // if code is incorrect, then test fails
	

	
	// parameterized test to verify multiplyForPositive method works correctly
	@ParameterizedTest
	@MethodSource("argumentsForMultiplyPositive")
	void assertThatTwoPositiveNumbersAreMultipliedCorrectly(int a, int b, int expected, boolean expectException) {
		// for valid inputs, assert that the code produces expected result
		if(!expectException) {
			assertThat(testDemo.multiplyPositive(a, b)).isEqualTo(expected);
		// otherwise check that IllegalArgumentException is thrown
		} else {
			assertThatThrownBy(() -> testDemo.multiplyPositive(a, b))
			.isInstanceOf(IllegalArgumentException.class);
		}
	}
	
	// test data for method multiplyPositive
	static Stream<Arguments> argumentsForMultiplyPositive(){
		return Stream.of(
				arguments(3, 4, 12, false),
				arguments(5, 6, 30, false),
				arguments(10, 2, 20, false),
				arguments(-3, 4, 0, true),
				arguments(0, 5, 0, true)
				);
	}
	
	// tests method which relies on random number generator
	@Test
	// uses Mockito spy to control output of random number generator to make it more predictable
	void assertThatNumberSquaredIsCorrect() {
		// tells spy to return specific value when method is called
		TestDemo mockDemo = spy(testDemo);
		doReturn(5).when(mockDemo).getRandomInt();
		int fiveSquared = mockDemo.randomNumberSquared();
		assertThat(fiveSquared).isEqualTo(25); // verifies method squared value is correct
	}
	
	
}
