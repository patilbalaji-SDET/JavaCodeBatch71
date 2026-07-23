package module1.basic.javaconcepts;

class Parenta {

	final void display() {
		System.out.println("Final Method");
	}
}

class Childa extends Parenta {

	// Not Allowed
	// void display() {}

}

public class FinalMethodDemo {
	public static void main(String[] args) {
		Childa c = new Childa();
		c.display();
	}
}