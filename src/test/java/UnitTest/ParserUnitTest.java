package UnitTest;

import com.picpay.infrastructure.parser.LineParser;
import com.picpay.infrastructure.parser.ParsedLine;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParserUnitTest {

    private final LineParser parser = new LineParser();

    @Test
    void should_parse_correctly() {

        String line = "0000000002                                     Medeiros00000123450000000111      256.2420201201";

        ParsedLine parsed = parser.getParsedLine(line);

        assertEquals(2L, parsed.userId());
        assertEquals("Medeiros", parsed.name());
        assertEquals(12345L, parsed.orderId());
        assertEquals(111L, parsed.productId());
        assertEquals(new BigDecimal("256.24"), parsed.value());
        assertEquals("2020-12-01", parsed.date());
    }
}
