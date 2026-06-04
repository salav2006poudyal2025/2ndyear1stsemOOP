package workshop1124;

//Abstract class
abstract class Appliance {
 // Concrete method
 void turnOn() {
     System.out.println("Appliance is turned on.");
 }
 
 // Abstract method
 abstract void operate();
}

class WashingMachine extends Appliance {
 @Override
 void operate() {
     System.out.println("Washing clothes...");
 }
}

public class Task8 {
 public static void main(String[] args) {
     WashingMachine wm = new WashingMachine();     
     wm.turnOn();   // Concrete method from parent class
     wm.operate();  // Implementation of abstract method
 }
}
