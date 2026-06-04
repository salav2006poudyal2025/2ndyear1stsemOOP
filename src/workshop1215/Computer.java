package workshop1215;

public class Computer {
 private Processor processor;

 // Computer constructor creates Processor internally
 public Computer(String processorBrand, int processorCores) {
     processor = new Processor(processorBrand, processorCores);
 }

 public void showComputer() {
     System.out.println("Computer details:");
     processor.showProcessor(); // Access Processor internally
 }
}
