package module1.basic.javaconcepts;

public class ConstructorOverloading {
	
	ConstructorOverloading(){
		System.out.println("default constructor");
		
	}
	ConstructorOverloading(String name){
		System.out.println("Name" +name);
		
	}
	
	ConstructorOverloading(String name,int age){
		System.out.println("Name " +name+ "" + "Age" +age);
	
		
	}

	public static void main(String[] args) {
		
		ConstructorOverloading obj1 = new ConstructorOverloading();
		ConstructorOverloading obj2 = new ConstructorOverloading("Balaji");
		ConstructorOverloading obj3 = new ConstructorOverloading("Balaji", 26);
	}

}
  