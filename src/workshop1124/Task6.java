package workshop1124;

class VVehicle {
 void start() {
     System.out.println("Vehicle started");
 }
}

class CCar extends VVehicle {
 @Override
 void start() {
     super.start();  // Calls the parent class method
     System.out.println("Car started");
 }
}

public class Task6 {
 public static void main(String[] args) {
     Car car = new Car();     
     car.start();
 }
}
