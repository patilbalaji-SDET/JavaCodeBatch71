package module1.basic.javaconcepts;

public class StringMutableDemo {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Java");

        sb.append(" Programming");
        System.out.println("Append: " + sb);

        sb.insert(4, " Language");
        System.out.println("Insert: " + sb);

        sb.replace(0, 4, "Python");
        System.out.println("Replace: " + sb);

        sb.delete(0, 6);
        System.out.println("Delete: " + sb);

        sb.reverse();
        System.out.println("Reverse: " + sb);
    }
}
