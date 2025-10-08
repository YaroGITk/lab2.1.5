import ru.io.ExchangeParser;
import ru.exceptions.InvalidDataException;
import ru.model.ExchangeRate;
import org.junit.jupiter.api.*;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class ExchangeParserTest {

    @Test
    void parseExchangeRatesFromFile_ok() throws IOException {
        String data = "USD EUR 1.234 2024.01.01\n";
        Scanner scanner = new Scanner(data);

        ExchangeParser parser = new ExchangeParser();
        List<ExchangeRate> list = parser.parseExchangeRatesFromData(scanner);
        assertEquals(1, list.size());
        assertEquals("USD", list.get(0).getCurrency1());
    }

    @Test
    void parseExchangeRatesFromFile_errorsAreAggregated() throws IOException {
        String data = "USD EUR notANum 2024.01.01\n";
        Scanner scanner = new Scanner(data);

        ExchangeParser parser = new ExchangeParser();
        assertThrows(InvalidDataException.class,
                () -> parser.parseExchangeRatesFromData(scanner));
    }
}
