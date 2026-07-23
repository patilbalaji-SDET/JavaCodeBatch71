package module1.basic.javaconcepts;

public class NonStaticMethodOverload {
	
	 void display() {
		System.out.println("welcome");
		
	}
	 void display(String name) {
		System.out.println("welcome" + name);
	}

	public static void main(String[] args) {
		NonStaticMethodOverload obj= new NonStaticMethodOverload();
		obj.display();
		obj.display("Java Program");

	}

}
 