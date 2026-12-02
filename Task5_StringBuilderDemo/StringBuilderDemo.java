package Task5_StringBuilderDemo;


public class StringBuilderDemo {
    public static void main(String[] args) {

        StringBuilder text =
                new StringBuilder("Hello Java");

        System.out.println("Original: " + text);

        // Append
        text.append(" Programming");
        System.out.println("After Append: " + text);

        // Insert at position 6
        text.insert(6, "World ");
        System.out.println("After Insert: " + text);

        // Replace characters from index 0 to 5
        text.replace(0, 5, "Welcome");
        System.out.println("After Replace: " + text);

        // Reverse
        text.reverse();
        System.out.println("After Reverse: " + text);
    }
}
