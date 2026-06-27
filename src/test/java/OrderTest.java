import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class Test1 {


    // A simple method to test
    public int add(int a, int b) {
        return a + b;
    }

    @Test
    public void testAddition() {
        CalculatorTest calc = new CalculatorTest();
        int result = calc.add(2, 3);
        assertEquals(5, result); // verifies that 2 + 3 = 5
    }

    @Test
    public void testPositiveNumber() {
        CalculatorTest calc = new CalculatorTest();
        int result = calc.add(10, 5);
        assertTrue(result > 0); // verifies result is positive
    }
}
