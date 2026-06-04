package tutorial1121;
class GrandParent {
	void displayGrant() {
		System.out.println("i am grandparents");
	}
}

class Parent extends GrandParent {
		void displayParent() {
			System.out.println("i am parents");
		}
}

class Child extends Parent {
	void displayChild() {
		System.out.println("i am child");
	}
}

public class MultilevelInheritance {
    public static void main(String[] args) {
    	        Child c = new Child();
    	        c.displayGrant();
    	        c.displayParent();
    	        c.displayChild();
    	        

    }
}

