package tutorial1121;
class Animal {
String name; double weight; String color; int age;

public Animal(String name, double weight, String color, int age) {
     this.name = name;     this.weight = weight;     this.color = color;     this.age = age;
 }
}

class Dog extends Animal {
String breed; boolean isIndoor;
public Dog(String name, double weight, String color, int age, String breed, boolean isIndoor) {
   super(name, weight, color, age);
   this.breed = breed;
   this.isIndoor = isIndoor;
}
}

class Cat extends Animal {
double height;
public Cat(String name, double weight, String color, int age, double height) {
   super(name, weight, color, age);
   this.height = height;
}
}

public class HierarchicalInheritance {
    public static void main(String[] args) {
        Dog dog = new Dog("bobo", 25.5, "Brownnnnnnnnnnn", 5, "Labrador", true);
        Cat cat = new Cat("obob", 4.8, "Whiteeeeeeeeeeeee", 2, 25);

        System.out.println("Dog Details:");
        System.out.println("Name: " + dog.name);
        System.out.println("Weight: " + dog.weight);
        System.out.println("Color: " + dog.color);
        System.out.println("Age: " + dog.age);
        System.out.println("Breed: " + dog.breed);
        System.out.println("Indoor Pet: " + dog.isIndoor);
        
        System.out.println("Cat Details:");
        System.out.println("Name: " + cat.name);
        System.out.println("Weight: " + cat.weight);
        System.out.println("Color: " + cat.color);
        System.out.println("Age: " + cat.age);
        System.out.println("Height: " + cat.height + " cm");
    }
}
