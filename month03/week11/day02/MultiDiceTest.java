import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MultiDiceTest {

    @Test
    public void testInvalidSidesDefaultsToSix() {
        MultiDice d1 = new MultiDice(1);
        MultiDice dNegative = new MultiDice(-5);
        assertEquals(6, d1.getSides());
        assertEquals(6, dNegative.getSides());
    }

    @Test
    public void testRollWithinBounds() {
        MultiDice md = new MultiDice(20);
        for (int i = 0; i < 200; i++) {
            int value = md.roll();
            assertTrue(value >= 1 && value <= 20);
        }
    }

    @Test
    public void testRollSum() {
        MultiDice md = new MultiDice(6);
        assertEquals(0, md.rollSum(0));
        assertEquals(0, md.rollSum(-4));

        int sum = md.rollSum(10);
        assertTrue(sum >= 10 && sum <= 60);
    }
}