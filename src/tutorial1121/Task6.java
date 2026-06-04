package tutorial1121;
class Shape {
  String color;
 public Shape(String color) {
     this.color = color;
 }
 public void printArea() {
     System.out.println("Area is undefined Shape.");
 }
}

class Rectangle extends Shape {
 double length;
 double width;
 public Rectangle(String color, double length, double width) {
     super(color); 
     this.length = length;
     this.width = width;
 }
 @Override
 public void printArea() {
     double area = length * width;
     System.out.println("Rectangle Area (" + color + "): " + area);
 }
}

class Square extends Shape {
 double side;
 public Square(String color, double side) {
     super(color); 
     this.side = side;
 }
 @Override
 public void printArea() {
     double area = side * side;
     System.out.println("Square Area (" + color + "): " + area);
 }
}

public class Task6 {
 public static void main(String[] args) {
     Rectangle rect = new Rectangle("Blue", 10, 5);
     rect.printArea();

     Square sq = new Square("Red", 7);
     sq.printArea();
 }
}

