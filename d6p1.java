/*
HOW TO CREATE:
1. Create a file named InterfaceDemo.java
2. Copy this full code into the file

HOW TO COMPILE:
javac InterfaceDemo.java

HOW TO RUN:
java InterfaceDemo
*/

interface A {
    void methodA1();
    void methodA2();
}

interface B {
    void methodB1();
    void methodB2();
}

interface C {
    void methodC1();
    void methodC2();
}

// New interface inheriting A, B, C
interface D extends A, B, C {
    void methodD();
}

// Concrete class
class Parent {
    void parentMethod() {
        System.out.println("Parent class method");
    }
}

// Child class implementing D and extending Parent
class Child extends Parent implements D {

    public void methodA1() {
        System.out.println("A1");
    }

    public void methodA2() {
        System.out.println("A2");
    }

    public void methodB1() {
        System.out.println("B1");
    }

    public void methodB2() {
        System.out.println("B2");
    }

    public void methodC1() {
        System.out.println("C1");
    }

    public void methodC2() {
        System.out.println("C2");
    }

    public void methodD() {
        System.out.println("D Method");
    }
}

public class InterfaceDemo {

    static void useA(A obj) {
        obj.methodA1();
    }

    static void useB(B obj) {
        obj.methodB1();
    }

    static void useC(C obj) {
        obj.methodC1();
    }

    static void useD(D obj) {
        obj.methodD();
    }

    public static void main(String args[]) {

        Child obj = new Child();

        obj.parentMethod();

        useA(obj);
        useB(obj);
        useC(obj);
        useD(obj);
    }
}