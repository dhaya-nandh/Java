class Student {
    private String name; // private data

    // setter - to set value
    public void setName(String name) {
        this.name = name;
    }

    // getter - to get value
    public String getName() {
        return name;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Student s = new Student();

        s.setName("Dhaya");
        System.out.println(s.getName());
    }
}
