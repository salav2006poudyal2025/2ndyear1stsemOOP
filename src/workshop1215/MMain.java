package workshop1215;

import java.util.ArrayList;
import java.util.List;

public class MMain {
 public static void main(String[] args) {
     // Create Book objects independently
     Book book1 = new Book("1984", "George Orwell");
     Book book2 = new Book("To Kill a Mockingbird", "Harper Lee");
     Book book3 = new Book("The Hobbit", "J.R.R. Tolkien");

     // Store books in a list
     List<Book> bookList = new ArrayList<>();
     bookList.add(book1);
     bookList.add(book2);
     bookList.add(book3);

     // Create Library object with existing books (aggregation)
     Library myLibrary = new Library(bookList);
     myLibrary.showLibrary();

     // Nullify the Library
     myLibrary = null;
     System.out.println("\nLibrary object is set to null.");

     // Book objects still exist independently
     System.out.println("\nAccessing Book objects independently:");
     book1.showBook();
     book2.showBook();
     book3.showBook();
 }
}
