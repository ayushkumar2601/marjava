/*
HOW TO CREATE:
1. Create a file named LambdaMax.java
2. Copy this code

HOW TO COMPILE:
javac LambdaMax.java

HOW TO RUN:
java LambdaMax
*/

interface MaxNumber {
    int maximum(int a, int b);
}

public class LambdaMax {

    public static void main(String args[]) {

        // Lambda expression
        MaxNumber obj = (a, b) -> (a > b) ? a : b;

        int result = obj.maximum(10, 20);

        System.out.println("Maximum Number = " + result);
    }
}