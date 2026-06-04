package tutorial1121;

abstract class Employee {
    
    void getDetails() {
        System.out.println("Details of all the employees");
    }
    
    abstract void calculateSalary();
}



class FullTimeEmployee extends Employee {
    double monthlySalary;
    
    FullTimeEmployee(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }
    
    @Override
    void calculateSalary() {
        System.out.println("Full-time Employee Salary: " + monthlySalary);
    }
}

class PartTimeEmployee extends Employee {
    double hourlySalary;
    int hoursWorked;
    
    PartTimeEmployee(double hourlyWage, int hoursWorked) {
        this.hourlySalary = hourlyWage;
        this.hoursWorked = hoursWorked;
    }
    
    @Override
    void calculateSalary() {
        double salary = hourlySalary * hoursWorked;
        System.out.println("Part-time Employee Salary: " + salary);
    }
}



public class Abstraction {
    public static void main(String[] args) {
        
        FullTimeEmployee fte = new FullTimeEmployee(30000);
        PartTimeEmployee pte = new PartTimeEmployee(200, 40);
        
        fte.getDetails();
        fte.calculateSalary();
        
        System.out.println();
        
        pte.getDetails();
        pte.calculateSalary();
    }
}
