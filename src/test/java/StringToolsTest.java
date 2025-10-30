
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringToolsTest {

    @Test
    void testConstructor() {
        new StringTools();
    }

    @Test
    void testNullString() {
        assertThrows(IllegalArgumentException.class, () -> {
            StringTools.safeSlice(null, 0, 3);
        });
    }

    @Test
    void testStartGreaterThanEnd() {
        assertEquals("", StringTools.safeSlice("hello", 4, 2));
    }

    @Test
    void testStartNegative() {
        assertEquals("hel", StringTools.safeSlice("hello", -2, 3));
    }

    @Test
    void testEndTooLarge() {
        assertEquals("ello", StringTools.safeSlice("hello", 1, 10));
    }

    @Test
    void testNormalSlice() {
        assertEquals("ell", StringTools.safeSlice("hello", 1, 4));
    }
}
