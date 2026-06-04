package tutorial1121;

interface banawot {
    void calculatePerimeter();
    void calculateArea();
}

class Circle implements banawot {
    int r = 100;
    public void calculateArea() {
        System.out.println("Area is " + (Math.PI * r * r));
    }
    public void calculatePerimeter() {
        System.out.println("Perimeter is " + (2 * Math.PI * r));
    }
}
class charkose implements banawot {
    int L = 100;
    int W = 10;   
    public void calculateArea() {
        System.out.println("Area is " + (L * W));
    }
    public void calculatePerimeter() {
        System.out.println("Perimeter is " + (2 * (L + W)));
    }
}

public class Interfaceeeee {
    public static void main(String[] args) {
        Circle c1 = new Circle();
        c1.calculateArea();
        c1.calculatePerimeter();      
        charkose r1 = new charkose();
        r1.calculateArea();
        r1.calculatePerimeter();
    }
}
