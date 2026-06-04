package workshop1215;

public class Car {
 private Engine engine;

 // Constructor receives Engine object (aggregation)
 public Car(Engine engine) {
     this.engine = engine;
 }

 public void showCar() {
     System.out.println("Car has the following engine:");
     engine.showEngine();
 }
}
