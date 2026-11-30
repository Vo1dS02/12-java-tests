import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class IntegerDecodeTest {

    @Test
    void emptyStringThrows() {
        assertThrows(NumberFormatException.class, () -> Integer.decode(""));
    }

    @Test
    void singleZeroIsDecimalZero() {
        assertEquals(0, Integer.decode("0"));
    }

    @Test
    void plainDecimal() {
        assertEquals(123, Integer.decode("123"));
    }

    @Test
    void plusSign() {
        assertEquals(123, Integer.decode("+123"));
    }

    @Test
    void minusSign() {
        assertEquals(-123, Integer.decode("-123"));
    }

    @Test
    void lowercaseHexPrefix() {
        assertEquals(31, Integer.decode("0x1F"));
    }

    @Test
    void uppercaseHexPrefix() {
        assertEquals(31, Integer.decode("0X1F"));
    }

    @Test
    void hashHexPrefix() {
        assertEquals(31, Integer.decode("#1F"));
    }

    @Test
    void octalPrefix() {
        assertEquals(8, Integer.decode("010"));
    }

    @Test
    void negativeHex() {
        assertEquals(-31, Integer.decode("-0x1F"));
    }

    @Test
    void minusAfterPrefixIsRejected() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("0x-1"));
    }

    @Test
    void plusAfterPrefixIsRejected() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("0x+1"));
    }

    @Test
    void integerMinValueThroughRetry() {
        assertEquals(Integer.MIN_VALUE, Integer.decode("-2147483648"));
    }

    @Test
    void positiveOverflowThrows() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("2147483648"));
    }

    @Test
    void integerMaxValueInHex() {
        assertEquals(Integer.MAX_VALUE, Integer.decode("0x7fffffff"));
    }

    @Test
    void integerMinValueInHexThroughRetry() {
        assertEquals(Integer.MIN_VALUE, Integer.decode("-0x80000000"));
    }
}