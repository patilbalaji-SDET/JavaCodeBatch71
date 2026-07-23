package module1.basic.javaconcepts;

public class VariableLocalGlobal {
	int a = 10;

	void Display() {
		int a = 15;

		System.out.println("Display Local Variable :" + (a));

	}

	public static void main(String[] args)

	{
		VariableLocalGlobal V = new VariableLocalGlobal();
		V.Display();
		System.out.println("Globle variable : " + (V.a));
	}

}
 