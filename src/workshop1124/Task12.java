package workshop1124;
interface A {
 default void show() {
     System.out.println("Interface A show method");
 }
}
interface B {
 default void show() {
     System.out.println("Interface B show method");
 }
}

//Class C implementing both interfaces
class C implements A, B {
 @Override
 public void show() {
     // Explicitly call show() from Interface A
     A.super.show();
     // Explicitly call show() from Interface B
     B.super.show();
     System.out.println("Class C overriding show method");
 }
}

public class Task12 {
 public static void main(String[] args) {
     C obj = new C();
     obj.show();
 }
}
