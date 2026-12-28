public class StringMethods {
    public static void main(String[] args) {
        String s = "Hello Java";

        System.out.println("Length: " + s.length());
        System.out.println("Char at 0: " + s.charAt(0));
        System.out.println("Uppercase: " + s.toUpperCase());
        System.out.println("Lowercase: " + s.toLowerCase());
        System.out.println("Substring: " + s.substring(6));
        System.out.println("Replace: " + s.replace("Java", "World"));
        System.out.println("Contains Java: " + s.contains("Java"));
        System.out.println("Index of J: " + s.indexOf('J'));
        System.out.println("Equals: " + s.equals("Hello Java"));
        System.out.println("Trim: " + "  Hello  ".trim());
        System.out.println("Split: ");
        for (String word : s.split(" ")) {
            System.out.println(word);
        }
    }
}