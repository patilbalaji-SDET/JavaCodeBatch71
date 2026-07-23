package module1.basic.javaconcepts;

public class StringFunctionsDemo {
    public static void main(String[] args) {

        String str = "  Java Programming  ";

        System.out.println("Length: " + str.length());

        System.out.println("Uppercase: " + str.toUpperCase());

        System.out.println("Lowercase: " + str.toLowerCase());

        System.out.println("Substring(5): "
                + str.substring(5));

        System.out.println("Substring(2,8): "
                + str.substring(2, 8));

        System.out.println("IndexOf(a): "
                + str.indexOf("a"));

        System.out.println("Trim: "
                + str.trim());

        System.out.println("Concat: "
                + str.concat(" Language"));
    }
}
