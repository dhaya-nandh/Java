package Java.Collection;

public class HashMap {
    public static void main(String[] args) {
        HashMap<String, Integer> marks = new HashMap<>();
        marks.put("Dhaya", 90);
        marks.put("Arun", 80);

        System.out.println(marks);
        System.out.println(marks.get("Dhaya"));
    }
}
    