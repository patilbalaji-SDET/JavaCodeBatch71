package module1.basic.javaconcepts;

public class Variable {
	
	int globalvar= 100;
	
	void show() {
		int localvar= 50;
		System.out.println("Local variable"+ localvar);
		System.out.println("global variable"+ globalvar);
	}
	

	public static void main(String[] args) {
		Variable obj= new Variable();
		obj.show();
		
	}

}
 