package workshop1117;

public class Area {
public static void main(String[] args) {

	    	double a = 500;
	        double b = 600;
	        double c = 700;

	        double s = (a + b + c) / 2;

	        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

	        System.out.println("Semi-perimeter (s): " + s);
	        System.out.println("Area of the triangle: " + area);
	    }
	}