package module1.basic.javaconcepts;

public class VariableShadow {
	int num=100;
	
	void display() {
		int num=50;
		System.out.println("Local Variable "+ num);
		System.out.println("global Variable "+ this.num);
		
	}
	public static void main(String[] args) {
		VariableShadow obj=new VariableShadow();
		obj.display();
	}

}
  