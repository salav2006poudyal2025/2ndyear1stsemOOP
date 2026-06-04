package workshop1215;

public class Maain {
 public static void main(String[] args) {
     // Create Engine independently
     Engine myEngine = new Engine("V8");

     // Pass the Engine into Car
     Car myCar = new Car(myEngine);
     myCar.showCar();

     // Set Car to null
     myCar = null;
     System.out.println("\nCar object is set to null.");

     // Engine object still exists independently
     System.out.println("Engine object still exists:");
     myEngine.showEngine();
 }
}
