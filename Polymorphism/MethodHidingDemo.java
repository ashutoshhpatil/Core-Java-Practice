package Polymorphism;

class Parent {

    static void display() {
        System.out.println("Parent static method");
    }
}

class Child extends Parent {

    static void display() {
        System.out.println("Child static method");
    }
}

public class MethodHidingDemo {

    public static void main(String[] args) {
        Parent p1 = new Child();
        p1.display();   /// Method Hiding Concept
    }
}