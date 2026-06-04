package workshop1124;

class Animalss {
 Animalss() {
     System.out.println("Animal created");
 }
}

class Dogss extends Animalss {
 Dogss() {
     super(); // Calls the parent class (Animal) constructor
     System.out.println("Dog created");
 }
}

public class Task5 {
 public static void main(String[] args) {
     Dogss dog = new Dogss();
 }
}
