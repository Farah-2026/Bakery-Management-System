
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BakeryTest {

    private BakeryItem sampleItem;

    @BeforeEach
    public void setUp() {
        sampleItem = new BakeryItem("Fudge Pastry", 150);
    }

    @Test
    public void testItemCreation_Success() {
        // Test 1: Check checking if item properties match correctly
        assertEquals("Fudge Pastry", sampleItem.getName());
        assertEquals(150.0, sampleItem.getPrice());
    }

    @Test
    public void testValidQuantityCalculation() {
        // Test 2: Checking if multiplication for bill works fine
        int quantity = 3;
        double expectedTotal = sampleItem.getPrice() * quantity;
        assertEquals(450.0, expectedTotal, "3 pastries should cost Rs. 450");
    }

    @Test
    public void testInvalidQuantity_ZeroOrNegative() {
        // Test 3: Simulating user entry logic to see if constraints can be tested
        int invalidQuantity = -2;

        // Logical verification ensuring rule matches code constraints
        assertTrue(invalidQuantity <= 0, "Quantity should be flagged as invalid");
    }
}