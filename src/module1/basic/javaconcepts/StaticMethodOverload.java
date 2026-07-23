package module1.basic.javaconcepts;

public class StaticMethodOverload {

	static void display() {
		System.out.println("welcome");
		
	}
	static void display(String name) {
		System.out.println("welcome" + name);
	}
	public static void main(String[] args) {
		
		display();
		display("java program");
	}

}
 