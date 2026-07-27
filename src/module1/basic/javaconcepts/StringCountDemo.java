package module1.basic.javaconcepts;

public class StringCountDemo {
    public static void main(String[] args) {

        String str = "Java@123 Programming!";

        int letters = 0;
        int digits = 0;
        int spaces = 0;
        int special = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (Character.isLetter(ch)) {
                letters++;
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (Character.isWhitespace(ch)) {
                spaces++;
            } else {
                special++;
            }
        }

        System.out.println("Letters = " + letters);
        System.out.println("Digits = " + digits);
        System.out.println("Spaces = " + spaces);
        System.out.println("Special Characters = " + special);
    }
}
