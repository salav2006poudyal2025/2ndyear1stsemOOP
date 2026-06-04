package workshop1124;

class Person {
 void displayInfo() {
     System.out.println("This is a person.");
 }
}

//Employee class inherits from Person
class Employee extends Person {
 void displayRole() {
     System.out.println("Role: Employee");
 }
}

//Manager class inherits from Employee
class Manager extends Employee {
 void displayDepartment() {
     System.out.println("Department: Management");
 }
}

public class Task2 {
 public static void main(String[] args) {
     Manager manager = new Manager();     
     manager.displayInfo();       // From Person
     manager.displayRole();       // From Employee
     manager.displayDepartment(); // From Manager
 }
}



