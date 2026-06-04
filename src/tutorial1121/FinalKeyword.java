package tutorial1121;

class Vehicle {
	final String brand="Tesala";
	
	void display()
	{
		System.out.println("vechical class dipaly method");
	}
}
class car extends Vehicle {
	@Override
	void display() {
		super.display();
		System.out.println("car class diplay methode");
	}
}

public class FinalKeyword {
 public static void main(String[] args) {
	car car1 = new car();
	car1.display();
 	}
}