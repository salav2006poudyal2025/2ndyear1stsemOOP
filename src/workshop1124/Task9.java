package workshop1124;

interface Runnable {
 void run();
}

//Class implementing the interface
class Caar implements Runnable {
 @Override
 public void run() {
     System.out.println("Car is running.");
 }
}

public class Task9 {
 public static void main(String[] args) {
     Caar car = new Caar();
     car.run();
 }
}
