import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FibonacciTest {

    @Test
    void testFibonacciZero() {
        assertEquals(0, Main.fibonacci(0));
    }

    @Test
    void testFibonacciOne() {
        assertEquals(1, Main.fibonacci(1));
    }

    @Test
    void testFibonacciTen() {
        assertEquals(55, Main.fibonacci(10));
    }

    @Test
    void testFibonacciFive() {
        assertEquals(5, Main.fibonacci(5));
    }

    @Test
    void testFibonacciFifteen(){
        assertEquals(610, Main.fibonacci(15));
    }
}