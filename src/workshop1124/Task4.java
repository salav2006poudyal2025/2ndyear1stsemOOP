package workshop1124;

// Interface
interface Flyable {
    void fly();
}

// Parent class 2 (via interface)
class Bird implements Flyable {
    @Override
    public void fly() {
        System.out.println("The bird is flying.");
    }
}

//Parent class 1
class AAnimal {
 void eat() {
     System.out.println("The animal is eating.");
 }
}

// Child class using Hybrid Inheritance
class Eagle extends AAnimal implements Flyable {

    @Override
    public void fly() {
        System.out.println("The eagle soars high in the sky!");
    }
}

public class Task4 {
    public static void main(String[] args) {
        Eagle eagle = new Eagle();
        eagle.eat();  // calling method from Animal
        eagle.fly();  // calling method from Flyable interface
    }
}
