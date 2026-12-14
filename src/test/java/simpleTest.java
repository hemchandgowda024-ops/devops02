
//package hem

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class simpleTest {

    simple obj = new simple();

    @Test
    public void testAddition() {
        assertEquals(30, obj.add(10, 20));
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, obj.subtract(20, 10));
    }

    @Test
    public void testMultiplication() {
        assertEquals(20, obj.multiply(5, 4));
    }
}
