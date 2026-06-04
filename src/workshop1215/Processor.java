package workshop1215;

public class Processor {
 private String brand;
 private int cores;

 public Processor(String brand, int cores) {
     this.brand = brand;
     this.cores = cores;
 }

 public void showProcessor() {
     System.out.println("Processor: " + brand + " with " + cores + " cores");
 }
}
