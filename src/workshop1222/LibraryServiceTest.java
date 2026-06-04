package workshop1222;
import org.junit.Assert;
import org.junit.*;
//import static org.junit.jupiter.api.Assertions.*;
//import org.junit.jupiter.api.*;
public class LibraryServiceTest {
	@BeforeClass
	public static void setupAll() {
		System.out.println("Runs once before all test cases");
	}
	@Before
	public void setup() {
		System.out.println("Runs before each test case");
	}
	@Test
	public void addBookTest() {
		LibraryService library = new LibraryService();
		library.addBook("Java");
		Assert.assertTrue(library.searchBook("Java"));
		System.out.println("Add Book Test Executed");
	}
	@Test
	public void searchBookTest() {
		LibraryService library = new LibraryService();
		library.addBook("Python");
		Assert.assertTrue(library.searchBook("Python"));
		Assert.assertFalse(library.searchBook("C++"));
		System.out.println("Search Book Test Executed");
	}
	@After
	public void cleanUp() {
		System.out.println("Runs after each test case");
	}
	@AfterClass
	public static void cleanUpAll() {
		System.out.println("Runs once after all test cases");
	}
}
//package workshop1222;
//import static org.junit.jupiter.api.Assertions.*;
//import org.junit.jupiter.api.*;
//public class LibraryServiceTest {
//    private LibraryService libraryService;
//    
//    @BeforeAll
//    public static void beforeAllTests() {
//        System.out.println("BeforeAll: Setting up test resources");
//    }
//    @BeforeEach
//    public void setUp() {
//        libraryService = new LibraryService();
//        System.out.println("BeforeEach: New LibraryService initialized");
//    }
//    @Test
//    public void testAddBook() {
//        libraryService.addBook("Java Programming");
//    }
//    @Test
//    public void testSearchBookFound() {
//        libraryService.addBook("Data Structures");
//        assertTrue(libraryService.searchBook("Data Structures"));
//    }
//    @Test
//    public void testSearchBookNotFound() {
//        libraryService.addBook("Operating Systems");
//        assertFalse(libraryService.searchBook("Database Systems"));
//    }
//    @AfterEach
//    public void tearDown() {
//        System.out.println("AfterEach: Test finished");
//    }
//    @AfterAll
//    public static void afterAllTests() {
//        System.out.println("AfterAll: Cleaning up resources");
//    }
//}
