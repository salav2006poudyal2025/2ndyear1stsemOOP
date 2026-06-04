package workshop1215;

public class Mainn {
 public static void main(String[] args) {
     // Create only a Computer object
     Computer myComputer = new Computer("Intel", 8);
     myComputer.showComputer();

     // Cannot create a Processor object independently
     // Processor p = new Processor("AMD", 6); // This is possible technically,
     // but if you remove Processor's constructor from public or make it package-private,
     // outside classes cannot instantiate it.
 }
}
