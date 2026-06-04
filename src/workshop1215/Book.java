package workshop1215;

public class Book {
 private String title;
 private String author;

 public Book(String title, String author) {
     this.title = title;
     this.author = author;
 }

 public void showBook() {
     System.out.println("Book: " + title + " by " + author);
 }
}

