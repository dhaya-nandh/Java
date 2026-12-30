class Student {
    int id;
    String name;

    // 1. Default Constructor
    Student() {
        id = 0;
        name = "Unknown";
        System.out.println("Default Constructor Called");
    }

    // 2. Parameterized Constructor
    Student(int i, String n) {
        id = i;
        name = n;
        System.out.println("Parameterized Constructor Called");
    }

    // 3. Copy Constructor
    Student(Student s) {
        id = s.id;
        name = s.name;
        System.out.println("Copy Constructor Called");
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();

        Student s2 = new Student(101, "Dhaya");
        s2.display();

        Student s3 = new Student(s2);
        s3.display();
    }
}