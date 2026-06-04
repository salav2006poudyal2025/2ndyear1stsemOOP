package workshop1124;

interface Swimable {
 void swim();
}
interface Flyables {
 void fly();
}

//Class implementing both interfaces
class Duck implements Swimable, Flyables {
 @Override
 public void swim() {
     System.out.println("Duck is swimming.");
 }
 @Override
 public void fly() {
     System.out.println("Duck is flying.");
 }
}

public class Task10 {
 public static void main(String[] args) {
     Duck duck = new Duck();    
     duck.swim();
     duck.fly();
 }
}
