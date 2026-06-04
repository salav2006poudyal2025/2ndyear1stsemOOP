package workshop1222;

public class Rectanglee extends Shape  {

	    private double length;
	    private double width;

	    public Rectanglee(double length, double width) {
	        this.length = length;
	        this.width = width;
	    }

	    @Override
	    public double area() {
	        return length * width;
	    }
	}
