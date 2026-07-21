package module1.basic.javaconcepts;

public class VariableAccessSpecifier {

    public int publicVar = 10;
    protected int protectedVar = 20;
    int defaultVar = 30;
    private int privateVar = 40;

    public static void main(String[] args) {

    	VariableAccessSpecifier obj = new VariableAccessSpecifier();

        System.out.println(obj.publicVar);
        System.out.println(obj.protectedVar);
        System.out.println(obj.defaultVar);
        System.out.println(obj.privateVar);
    }
}
