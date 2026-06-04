package tutorial1121;
class Person {
    String name;
    int age;

public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Employeeee extends Person {
    int employeeId;
	 public Employeeee(String name, int age, int employeeId) {
	        super(name, age);
	        this.employeeId = employeeId;
	    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
    }
}
public class SingleInheritance {
    public static void main(String[] args) {
        Employeeee emp = new Employeeee("Salav", 2005, 10111111);
        emp.display();
    }
}
