package module1.basic.javaconcepts;

public class OverLoading {

	// constructor overloading
	OverLoading() {
		System.out.println("Default contructor");

	}

	OverLoading(String name) {
		System.out.println("Constructor with name" + name);

	}
 
	// static method overloading

	static void display() {
		System.out.println("without parameter");
	}

	static void display(String name) {
		System.out.println("with parameter" + name);
	}

	// non static method overloading
	void show() {
		System.out.println("without parameter");
	}

	void show(String name) {
		System.out.println("with parameter" + name);
	}

	public static void main(String[] args) {

		// constructor overloading
		OverLoading obj1 = new OverLoading();
	 	OverLoading obj2 = new OverLoading("parameterized constructor");

		// static method overloading

		display();
		display("parameter");

		// non static method overloading
		obj1.show();
		obj2.show("parameter");

	}

}
