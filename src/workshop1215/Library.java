package workshop1215;

import java.util.ArrayList;
import java.util.List;

public class Library {
 private List<Book> books;

 public Library(List<Book> books) {
     // Aggregation: Library just holds references to existing Book objects
     this.books = books;
 }

 public void showLibrary() {
     System.out.println("Library contains:");
     for (Book b : books) {
         b.showBook();
     }
 }
}
