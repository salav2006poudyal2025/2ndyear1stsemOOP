package workshop1222;

import java.util.ArrayList;

public class LibraryService {

	ArrayList<String> books = new ArrayList<>();

	public void addBook(String bookName) {
		books.add(bookName);
	}

	public boolean searchBook(String bookName) {
		return books.contains(bookName);
	}
}
//package workshop1222;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class LibraryService {
//
//    private List<String> books = new ArrayList<>();
//
//    public void addBook(String title) {
//        books.add(title);
//    }
//
//    public boolean searchBook(String title) {
//        return books.contains(title);
//    }
//}