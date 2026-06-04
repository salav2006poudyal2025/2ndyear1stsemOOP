package workshop1117;

	import java.util.Scanner;
	public class Totalcost {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter the quantity of items: ");
	        int qu = scanner.nextInt();

	        System.out.print("Enter the price per item: ");
	        double pricePerItem = scanner.nextDouble();

	        double totalCost = qu * pricePerItem;

	        System.out.println("The total cost is: " + totalCost);

	        scanner.close();
	    }
	}
