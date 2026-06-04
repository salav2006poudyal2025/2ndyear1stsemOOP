package workshop1222;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
public class CalculatorrTest {
    private Calculatorr Calculatorr;
    // Runs ONCE before all test methods
    @BeforeAll
    static void setUpBeforeClass() {
        System.out.println("Starting Calculatorr Test Suite...");
    }
    // Runs BEFORE each test method
    @BeforeEach
    void setUp() {
        Calculatorr = new Calculatorr();
        System.out.println("Calculatorr initialized");
    }
    @Test
    void testAddition() {
        assertEquals(10, Calculatorr.add(5, 5));
    }
    @Test
    void testSubtraction() {
        assertEquals(2, Calculatorr.subtract(5, 3));
    }
    @Test
    void testMultiplication() {
        assertEquals(15, Calculatorr.multiply(3, 5));
    }
    @Test
    void testDivision() {
        assertEquals(4, Calculatorr.divide(8, 2));
    }
    // Runs AFTER each test method
    @AfterEach
    void tearDown() {
        System.out.println("Test completed\n");
    }
    // Runs ONCE after all test methods
    @AfterAll
    static void tearDownAfterClass() {
        System.out.println("Calculatorr Test Suite finished.");
    }
}
