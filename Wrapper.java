public class WrapperDemo {
    public static void main(String[] args) {

        // Autoboxing: primitive -> wrapper (automatic)
        int a = 10;
        Integer obj = a;
        System.out.println("Autoboxing: " + obj);

        // Unboxing: wrapper -> primitive (automatic)
        Integer obj2 = 20;
        int b = obj2;
        System.out.println("Unboxing: " + b);

        // Manual Boxing
        Integer obj3 = Integer.valueOf(30);
        System.out.println("Manual Boxing: " + obj3);

        // Manual Unboxing
        int c = obj3.intValue();
        System.out.println("Manual Unboxing: " + c);

        // Wrapper class methods
        String s = "123";
        int num = Integer.parseInt(s);
        System.out.println("parseInt: " + (num + 10));

        System.out.println("Max value: " + Integer.MAX_VALUE);
        System.out.println("Min value: " + Integer.MIN_VALUE);

        Character ch = 'A';
        System.out.println("Is Letter: " + Character.isLetter(ch));
        System.out.println("Is Digit: " + Character.isDigit('5'));
    }
}