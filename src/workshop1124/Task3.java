package workshop1124;

class Animal {
 void sound() {
     System.out.println("Some generic animal sound");
 }
}

//Dog class inherits from Animal
class Dog extends Animal {
 @Override
 void sound() {
     System.out.println("Bark");
 }
}

//Cat class inherits from Animal
class Cat extends Animal {
 @Override
 void sound() {
     System.out.println("Meow");
 }
}

public class Task3 {
 public static void main(String[] args) {
     Dog dog = new Dog();
     Cat cat = new Cat();     
     dog.sound(); 
     cat.sound(); 
 }
}

