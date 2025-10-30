
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DateUtilsTest {

    @Test
    void testConstructor() {
        new DateUtils();
    }

    @Test
    void testNotDivisibleBy4() {
        assertFalse(DateUtils.isLeapYear(2023));  // C1
    }

    @Test
    void testDivisibleBy4NotBy100() {
        assertTrue(DateUtils.isLeapYear(2024));   // C2
    }

    @Test
    void testDivisibleBy100NotBy400() {
        assertFalse(DateUtils.isLeapYear(1900));  // C4
    }

    @Test
    void testDivisibleBy400() {
        assertTrue(DateUtils.isLeapYear(2000));   // C3
    }
}
