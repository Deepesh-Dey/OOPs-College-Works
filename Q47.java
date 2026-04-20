//Write a program that make use of multi-level inheritance, this, and super keyword.
//Solution From GPT: 

class Grandparent {
    int a;

    Grandparent(int a) {
        this.a = a;   // using this
    }

    void showA() {
        System.out.println("Value of a (Grandparent): " + a);
    }
}

class Parent extends Grandparent {
    int b;

    Parent(int a, int b) {
        super(a);     // using super to call parent constructor
        this.b = b;   // using this
    }

    void showB() {
        System.out.println("Value of b (Parent): " + b);
    }
}

class Child extends Parent {
    int c;

    Child(int a, int b, int c) {
        super(a, b);  // calling Parent constructor
        this.c = c;   // using this
    }

    void showC() {
        System.out.println("Value of c (Child): " + c);
    }

    void display() {
        super.showA();  // calling method from Grandparent via Parent
        super.showB();  // calling Parent method
        System.out.println("Value of c (Child): " + c);
    }
}

public class Q47 {
    public static void main(String[] args) {
        Child obj = new Child(10, 20, 30);
        obj.display();
    }
}