package module1.basic.javaconcepts;

class Animall {
	void eat() {
		System.out.println("Animal Eats");
	}
}

class Dogg extends Animall {
	void bark() {
		System.out.println("Dog Barks");
	}
}

class Puppy extends Dogg {
	void weep() {
		System.out.println("Puppy Weeps");
	}
}

public class MultiLevelInheritance {
	public static void main(String[] args) {

		Puppy p = new Puppy();

		p.eat();
		p.bark();
		p.weep();
	}
}
 