package Java.Collection;

public class HashSet {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();
        names.add("Dhaya");
        names.add("Arun");
        names.add("Dhaya"); // duplicate remove aagidum

        System.out.println(names);
    }
}

