
package main;

import math.MathOperation;
import strings.StringOperation;

public class Main {

    public static void main(String[] args) {

        MathOperation m = new MathOperation();

        System.out.println("Addition: " + m.add(20, 10));

        System.out.println("Multiplication: " + m.multiply(20, 10));

        System.out.println("Subtraction: " + m.subtract(20, 10));

        System.out.println("Division: " + m.divide(20, 10));

        StringOperation s = new StringOperation();

        s.display();
    }
}
