/**
 * @name        Simple Java Calculator
 * @package     ph.calculator
 * @file        Main.java
 * @author      SORIA Pierre-Henry
 * @email       pierrehs@hotmail.com
 * @link        http://github.com/pH-7
 * @copyright   Copyright Pierre-Henry SORIA, All Rights Reserved.
 * @license     Apache (http://www.apache.org/licenses/LICENSE-2.0)
 */

package simplejavacalculator;

import static java.lang.Double.NaN;
import static java.lang.Math.log;
import static java.lang.Math.log10;
import static java.lang.Math.pow;
import java.math.BigDecimal;
import java.math.MathContext;

public class Calculator {

    public enum BiOperatorModes {
        normal, add, minus, multiply, divide , xpowerofy 
    }

    public enum MonoOperatorModes {
        square, squareRoot, oneDividedBy, cos, sin, tan, log, rate, abs, ln, negate, cube, factorial,
    }

    private Double num1, num2;
    private BiOperatorModes mode = BiOperatorModes.normal;

    private Double calculateBiImpl() {
        if (mode.equals(BiOperatorModes.normal)) {
            return num2;
        }
        if (mode.equals(BiOperatorModes.add)) {
            if (num2 != 0) {
                return num1 + num2;
            }

            return num1;
        }
        if (mode.equals(BiOperatorModes.minus)) {
            return num1 - num2;
        }
        if (mode.equals(BiOperatorModes.multiply)) {
            return num1 * num2;
        }
        if (mode.equals(BiOperatorModes.divide)) {
            if (num2 == 0) {
                throw new ArithmeticException("Cannot divide by zero"); 
            }
            return num1 / num2;
        }
        if (mode.equals(BiOperatorModes.xpowerofy)) {
            return pow(num1,num2);
        }

        // never reach
        throw new Error();
    }

    public Double calculateBi(BiOperatorModes newMode, Double num) {
        if (mode.equals(BiOperatorModes.normal)) {
            num2 = 0.0;
            num1 = num;
            mode = newMode;
            return NaN;
        } else {
            num2 = num;
            num1 = calculateBiImpl();
            mode = newMode;
            return num1;
        }
    }

    public Double calculateEqual(Double num) {
        if (mode.equals(BiOperatorModes.normal)) {
            return num;
        }
        return calculateBi(BiOperatorModes.normal, num);
    }

    public void changeOperator(BiOperatorModes newMode) {
        if (!mode.equals(BiOperatorModes.normal)) {
            mode = newMode;
        }
    }

    public static String format(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return "Error";
        }
        return BigDecimal.valueOf(value)
                .round(new MathContext(12))
                .stripTrailingZeros()
                .toPlainString();
    }

    public Double reset() {
        num2 = 0.0;
        num1 = 0.0;
        mode = BiOperatorModes.normal;

        return NaN;
    }
    
    public Double calculateMono(MonoOperatorModes newMode, Double num) {
        if (newMode.equals(MonoOperatorModes.square)) {
            return num * num;
        }
        if (newMode.equals(MonoOperatorModes.cube)) {
            return num * num * num;
        }
        if (newMode.equals(MonoOperatorModes.squareRoot)) {
            if (num < 0) {
                throw new ArithmeticException("Cannot take square root of a negative value"); 
            }
            return Math.sqrt(num);
        }
        if (newMode.equals(MonoOperatorModes.negate)) {
            return -num;
        }
        if (newMode.equals(MonoOperatorModes.oneDividedBy)) {
            return 1 / num;
        }
        if (newMode.equals(MonoOperatorModes.cos)) {
            return Math.cos(Math.toRadians(num));
        }
        if (newMode.equals(MonoOperatorModes.sin)) {
            return Math.sin(Math.toRadians(num));
        }
        if (newMode.equals(MonoOperatorModes.tan)) {
            if (num == 0 || num % 180 == 0 ) {
                return 0.0;
            }
            if (num % 90 == 0.0 && num % 180 != 0.0) {
                return NaN;
            }

            return Math.tan(Math.toRadians(num));
        }
        if (newMode.equals(MonoOperatorModes.log)) {
            if (num == 0) {
                throw new ArithmeticException("Cannot take log of zero"); 
            }
            if (num < 0) {
                throw new ArithmeticException("Cannot take log of a negative value"); 
            }
            return log10(num);
        }
        if (newMode.equals(MonoOperatorModes.ln)) {
            if (num == 0) {
                throw new ArithmeticException("Cannot take natural log of zero"); 
            }
            if (num < 0) {
                throw new ArithmeticException("Cannot take natural log of a negative value"); 
            }
            return log(num);
        }
        if (newMode.equals(MonoOperatorModes.rate) ) {
            return num / 100;
        }
        if (newMode.equals(MonoOperatorModes.abs)){
            return Math.abs(num);
        }
        if (newMode.equals(MonoOperatorModes.factorial)) {
            if (num < 0) {
                throw new ArithmeticException("Cannot take factorial of a negative value"); 
            }
            if (num != Math.floor(num)) {
                throw new ArithmeticException("Cannot take factorial of a non-integer value"); 
            }
            if (num > 170) {
                throw new ArithmeticException("Cannot take factorial of a value greater than 170"); 
            }
            double result = 1;
            for (int i = 1; i <= num; i++) {
                result *= i;
            }
            return result;
        }

        // never reach
        throw new Error();
    }

}

