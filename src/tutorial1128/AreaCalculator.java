/*Task 2: 
Create a class AreaCalculator with method calculateArea and perform the following tasks:
Create an overloaded method named calculateArea to 
compute and display the area of a rectangle using length and width.
Overload the calculateArea method to calculate and display the area of a square using the side length.
Overload the calculateArea method again to calculate and display the area of a triangle using base and height.
*/

package tutorial1128;

// Class that contains overloaded methods
class AreaCalculatorrr {

    // Method to calculate the area of a rectangle
    public void calculateArea(int length, int width) {
        double area = length * width; 
        System.out.println("Area of Rectangle: " + area);
    }

    // Method to calculate the area of a square
    public void calculateArea(int side) {
        double area = side * side;
        System.out.println("Area of Square: " + area);
    }

    // Method to calculate the area of a triangle
    // The boolean parameter 'isTriangle' is only used to differentiate the method signature
    public void calculateArea(double base, double height, boolean isTriangle) {
        double area = 0.5 * base * height; 
        System.out.println("Area of Triangle: " + area);
    }
}

public class AreaCalculator {
    public static void main(String[] args) {

        // Creating an object of AreaCalculatorrr class
        AreaCalculatorrr calc = new AreaCalculatorrr();

        // Calling overloaded methods
        calc.calculateArea(10, 20);               // Calls rectangle area method
        calc.calculateArea(5);                    // Calls square area method
        calc.calculateArea(10.5, 15, true);       // Calls triangle area method
    }
}
