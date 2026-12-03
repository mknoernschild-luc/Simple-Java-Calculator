package simplejavacalculatorTest;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static java.lang.Double.NaN;

import java.beans.Transient;
import java.lang.Math;


import simplejavacalculator.Calculator;

class CalculatorTest {
	
	@Test
	void calculateBiNormalTest() {
		Calculator calculator = new Calculator();
		calculator.calculateBi(Calculator.BiOperatorModes.normal, 2.0);
		Assertions.assertEquals(NaN, calculator.calculateBi(Calculator.BiOperatorModes.normal, 3.0));
    }
	
	@Test
	void calculateBiAddTest() {
		Calculator calculator = new Calculator();
		calculator.calculateBi(Calculator.BiOperatorModes.add, 3.0);
		Assertions.assertEquals(5.5, calculator.calculateBi(Calculator.BiOperatorModes.normal, 2.5));
	}
	
	@Test
	void calculateBiMinusTest() {
		Calculator calculator = new Calculator();
		calculator.calculateBi(Calculator.BiOperatorModes.minus, 3.1415);
		Assertions.assertEquals(2.0415, calculator.calculateBi(Calculator.BiOperatorModes.normal, 1.1));
	}
	
	@Test
	void calculateBiMultiplyTest() {
		Calculator calculator = new Calculator();
		calculator.calculateBi(Calculator.BiOperatorModes.multiply, 3.2);
		Assertions.assertEquals(6.4, calculator.calculateBi(Calculator.BiOperatorModes.normal, 2.0));
	}
	
	@Test
	void calculateBiDivideTest() {
		Calculator calculator = new Calculator();
		calculator.calculateBi(Calculator.BiOperatorModes.divide, 6.4);
		Assertions.assertEquals(3.2, calculator.calculateBi(Calculator.BiOperatorModes.normal, 2.0));
	}
	
	@Test
	void calculateEqualTest() {
		Calculator calculator = new Calculator();
		calculator.calculateBi(Calculator.BiOperatorModes.add, 6.4);
		calculator.calculateBi(Calculator.BiOperatorModes.add, 2.0);
		Assertions.assertEquals(11.4, calculator.calculateEqual(3.0));
	}
	
	@Test
	void resetTest() {
		Calculator calculator = new Calculator();
		calculator.calculateBi(Calculator.BiOperatorModes.add, 6.4);
		Assertions.assertEquals(8.4, calculator.calculateBi(Calculator.BiOperatorModes.add, 2.0));
		Assertions.assertEquals(NaN, calculator.reset());		
	}
	
	@Test
	void CalculateMonoSquareTest() {
		Calculator calculator = new Calculator();
		Assertions.assertEquals(9.0, calculator.calculateMono(Calculator.MonoOperatorModes.square, 3.0));
	}

	@Test
	void CalculateMonoCubeTest() {
		Calculator calculator = new Calculator();
		Assertions.assertEquals(27.0, calculator.calculateMono(Calculator.MonoOperatorModes.cube, 3.0));
	}
	
	@Test
	void CalculateMonoSquareRootTest() {
		Calculator calculator = new Calculator();
		Assertions.assertEquals(5.0, calculator.calculateMono(Calculator.MonoOperatorModes.squareRoot, 25.0));
	}
	
	@Test
	void CalculateMonoOneDividedByTest() {
		Calculator calculator = new Calculator();
		Assertions.assertEquals(0.10, calculator.calculateMono(Calculator.MonoOperatorModes.oneDividedBy, 10.0));
	}
	
	@Test
	void CalculateMonoSinTest() {
		Calculator calculator = new Calculator();
		Assertions.assertEquals(0.5, calculator.calculateMono(Calculator.MonoOperatorModes.sin, 30.0), 0.0000000001);
	}
	
	@Test
	void CalculateMonoCosTest() {
		Calculator calculator = new Calculator();
		Assertions.assertEquals(0.5, calculator.calculateMono(Calculator.MonoOperatorModes.cos, 60.0), 0.0000000001);
	}
	
	@Test
	void CalculateMonoTanTest() {
		Calculator calculator = new Calculator();
		Assertions.assertEquals(1.0, calculator.calculateMono(Calculator.MonoOperatorModes.tan, 45.0), 0.0000000001);
	}
	
	@Test
	void CalculateMonoLogTest() {
		Calculator calculator = new Calculator();
		Assertions.assertEquals(2.0, calculator.calculateMono(Calculator.MonoOperatorModes.log, 100.0));
	}
	
	@Test
	void CalculateMonoRateTest() {
		Calculator calculator = new Calculator();
		Assertions.assertEquals(.75, calculator.calculateMono(Calculator.MonoOperatorModes.rate, 75.0));
	}
	
	@Test
	void CalculateMonoAbsTest() {
		Calculator calculator = new Calculator();
		Assertions.assertEquals(3.0, calculator.calculateMono(Calculator.MonoOperatorModes.abs, -3.0));
		Assertions.assertEquals(3.0, calculator.calculateMono(Calculator.MonoOperatorModes.abs, 3.0));
	}

	@Test
	void CalculateMonoNegateTest() {
    	Calculator calculator = new Calculator();
    	Assertions.assertEquals(-5.0, calculator.calculateMono(Calculator.MonoOperatorModes.negate, 5.0));
		Assertions.assertEquals(3.0, calculator.calculateMono(Calculator.MonoOperatorModes.negate, -3.0));
	}


	@Test 
	void divideByZeroThrows() {
		Calculator calculator = new Calculator();
		calculator.calculateBi(Calculator.BiOperatorModes.divide, 5.0);
		Assertions.assertThrows(ArithmeticException.class,
				() -> calculator.calculateEqual(0.0));
	}

	@Test
	void squareRootThrows() {
		Calculator calculator = new Calculator();
		Assertions.assertThrows(ArithmeticException.class,
				() -> calculator.calculateMono(Calculator.MonoOperatorModes.squareRoot, -4.0));
	}

	@Test
	void logOfZeroThrows() {
		Calculator calculator = new Calculator();
		Assertions.assertThrows(ArithmeticException.class,
				() -> calculator.calculateMono(Calculator.MonoOperatorModes.log, 0.0));
	}

	@Test
	void logOfNegValueThrows() {
		Calculator calculator = new Calculator();
		Assertions.assertThrows(ArithmeticException.class,
				() -> calculator.calculateMono(Calculator.MonoOperatorModes.log, -1.0));
	}

	@Test
	void lnOfZeroThrows() {
		Calculator calculator = new Calculator();
		Assertions.assertThrows(ArithmeticException.class,
				() -> calculator.calculateMono(Calculator.MonoOperatorModes.ln, 0.0));
	}

	@Test
	void lnOfNegValueThrows() {
		Calculator calculator = new Calculator();
		Assertions.assertThrows(ArithmeticException.class,
				() -> calculator.calculateMono(Calculator.MonoOperatorModes.ln, -1.0));
	}

	@Test
	void factorialOfNegValueThrows() {
		Calculator calculator = new Calculator();
		Assertions.assertThrows(ArithmeticException.class,
				() -> calculator.calculateMono(Calculator.MonoOperatorModes.factorial, -1.0));
	}
	
	@Test
	void factorialOfNonIntegerThrows() {
		Calculator calculator = new Calculator();
		Assertions.assertThrows(ArithmeticException.class,
				() -> calculator.calculateMono(Calculator.MonoOperatorModes.factorial, 3.5));
	}

	@Test
	void factorialOfLargeValueThrows() {
		Calculator calculator = new Calculator();
		Assertions.assertThrows(ArithmeticException.class,
				() -> calculator.calculateMono(Calculator.MonoOperatorModes.factorial, 200.0));
	}

	@Test 
	void equalsTwiceKeepsResult() {
		Calculator calculator = new Calculator();
		calculator.calculateBi(Calculator.BiOperatorModes.add, 2.0);
		calculator.calculateEqual(3.0);
		Assertions.assertEquals(5.0, calculator.calculateEqual(5.0));
	}

	@Test 
	void changingOperatorBeforeEquals() {
		Calculator calculator = new Calculator();
		calculator.calculateBi(Calculator.BiOperatorModes.add, 9.0);
		calculator.changeOperator(Calculator.BiOperatorModes.minus);
		Assertions.assertEquals(5.0, calculator.calculateEqual(4.0));
	}

	@Test 
	void formatWholeNumberWithoutDecimal() {
		Assertions.assertEquals("5", Calculator.format(5.0));
	}

	@Test 
	void formatDouble() {
			Assertions.assertEquals("2.5", Calculator.format(2.5));
	}

	@Test 
	void formatNegativeTest() {
		Assertions.assertEquals("-12", Calculator.format(-12.0));
	}
	@Test 
	void formatDoubleAddTest() {
		Assertions.assertEquals("0.3", Calculator.format(0.1 + 0.2));
	}

}
