public class StringBuffer {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");

        sb.append(" Java");
        System.out.println("Append: " + sb);

        sb.insert(6, "World ");
        System.out.println("Insert: " + sb);

        sb.replace(6, 11, "Java");
        System.out.println("Replace: " + sb);

        sb.delete(6, 11);
        System.out.println("Delete: " + sb);

        sb.reverse();
        System.out.println("Reverse: " + sb);

        sb.reverse();
        System.out.println("Capacity: " + sb.capacity());
        System.out.println("Length: " + sb.length());
    }
}
