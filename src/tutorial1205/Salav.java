package tutorial1205;

public class Salav {
	
    public static void main(String[] args) {
    	
        int a=10;
        int b=0;
        int arr[]= {1,2,3,4};
        
        try {
            System.out.println(arr[3]);
            int result=a/b;
            System.out.println("result is:"+result);
            
        }catch(ArithmeticException ea) {
            System.out.println("Arthmetic error");
        }catch(ArrayIndexOutOfBoundsException aie) {
            System.out.println("unable to access that index");
        }catch(Exception e) {
            System.out.println("Divided by zero exception...");
        }
        
        System.out.println("important part of program....");
        System.out.println("important part of program....");
    }
}