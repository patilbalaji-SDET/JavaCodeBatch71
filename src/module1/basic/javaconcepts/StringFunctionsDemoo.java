package module1.basic.javaconcepts;

public class StringFunctionsDemoo {
    public static void main(String[] args) {

        String str = "  Java Programming  ";

        System.out.println("Original String: " + str);

        System.out.println("Length: " + str.length());

        System.out.println("Upper Case: " + str.toUpperCase());

        System.out.println("Lower Case: " + str.toLowerCase());

        System.out.println("Substring(Start Index): "
                + str.substring(5));

        System.out.println("Substring(Start,End): "
                + str.substring(2, 8));

        System.out.println("Replace: "
                + str.replace("Java", "Python"));

        System.out.println("ReplaceAll: "
                + str.replaceAll("a", "@"));

        System.out.println("Trim: "
                + str.trim());

        System.out.println("CharAt(3): "
                + str.charAt(3));

        System.out.println("Concat: "
                + str.concat(" Language"));

        String arr[] = str.trim().split(" ");

        System.out.println("Split Output:");

        for (String s : arr) {
            System.out.println(s);
        }
    }
}
