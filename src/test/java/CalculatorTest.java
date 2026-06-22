
import com.ap.BasicCalculator;
import com.ap.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CalculatorTest {
    @Test
    void testAdd() {
        Calculator calc = new BasicCalculator();
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void testSubtract() {
        Calculator calc = new BasicCalculator();
        assertEquals(2, calc.subtract(5, 3));
    }

    @Test
    void testMultiply() {
        Calculator calc = new BasicCalculator();
        assertEquals(6, calc.multiply(2, 3));
    }
}