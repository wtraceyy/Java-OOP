package soil;

/* There are two types: compile-time (method overloading)
   and runtime polymorphism (method overriding). */

public class Polymorphism {

    void draw() {
        System.out.println("drawing...");
    }
}

class Rectangle extends Polymorphism {

    void draw() {
        System.out.println("drawing rectangle...");
    }
}

class Circle extends Polymorphism {

    void draw() {
        System.out.println("drawing circle...");
    }
}

class Triangle extends Polymorphism {

    void draw() {
        System.out.println("drawing triangle...");
    }
}

class Testpolymorphism {

    public static void main(String[] args) {

        Polymorphism p;

        p = new Rectangle();
        p.draw();

        p = new Circle();
        p.draw();

        p = new Triangle();
        p.draw();
    }
}