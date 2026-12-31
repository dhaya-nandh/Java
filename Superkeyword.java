class Animal {
    String color = "White";

    Animal() {
        System.out.println("Animal Constructor");
    }

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    String color = "Black";

    Dog() {
        super(); // parent constructor
        System.out.println("Dog Constructor");
    }

    void display() {
        System.out.println("Dog color: " + color);
        System.out.println("Animal color: " + super.color); // parent variable
        super.eat(); // parent method
    }
}

public class SuperDemo {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.display();
    }
}