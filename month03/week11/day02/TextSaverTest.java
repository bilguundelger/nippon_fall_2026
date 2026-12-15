

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * The test class TextSaverTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class TextSaverTest {

    @TempDir
    Path tempDir;

    @Test
    public void testSaveTextWritesAndHandlesNull() throws IOException {
        TextSaver saver = new TextSaver();
        Path file = tempDir.resolve("note.txt");

        assertTrue(saver.saveText(file.toString(), "Sain baina uu"));
        assertEquals("Sain baina uu", Files.readString(file));
        assertFalse(saver.saveText(null, "Test"));
    }
}