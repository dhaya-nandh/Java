class Student {
    int id;
    String name;
    static String college = "ABC College"; // shared for all objects

    Student(int i, String n) {
        id = i;
        name = n;
    }

    static void changeCollege() {
        college = "XYZ College";
    }

    void display() {
        System.out.println(id + " " + name + " " + college);
    }
}

public class StaticDemo {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Dhaya");
        Student s2 = new Student(102, "Nandh");
        s1.display();
        s2.display();

        Student.changeCollege();
        s1.display();
        s2.display();
    }
}