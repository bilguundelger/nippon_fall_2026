

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GymLockerRowTest {
    @Test
    public void testAllLockersInitiallyFree() {
        GymLockerRow row = new GymLockerRow(5);
        assertEquals(0, row.countOccupied());
    }

    @Test
    public void testAssignLockerAndPreventOverwrite() {
        GymLockerRow row = new GymLockerRow(3);
        assertTrue(row.assignLocker(1, "Бат"));
        assertFalse(row.assignLocker(1, "Сараа"));
        assertEquals(1, row.countOccupied());
    }

    @Test
    public void testInvalidIndexNullRejected() {
        GymLockerRow row = new GymLockerRow(3);
        assertFalse(row.assignLocker(3, "Тэмүүлэн"));
        assertFalse(row.assignLocker(0, null));
        assertEquals(0, row.countOccupied());
    }
}