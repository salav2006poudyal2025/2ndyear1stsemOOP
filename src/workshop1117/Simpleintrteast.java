package workshop1117;
import java.util.Scanner;

public class Simpleintrteast {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter Principle: ");
    double P = sc.nextDouble();
    
    System.out.print("Enter Time: ");
    double T = sc.nextDouble();
    		
    System.out.print("Enter Rate: ");
    double R = sc.nextDouble();

    double calculate = (P*T*R)/100;
    
    System.out.println("The simple interest is: " + calculate);

    sc.close();
}
}   