import ru.model.CurrencyPair;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CurrencyPairTest {
    @Test
    void uppercasingAndToString() {
        CurrencyPair pair = new CurrencyPair("usd","eur");
        assertEquals("USD/EUR", pair.toString());
    }

    @Test
    void differentCodesRequired() {
        assertThrows(IllegalArgumentException.class, () -> new CurrencyPair("usd","USD"));
    }

    @Test
    void equalsHashCode() {
        CurrencyPair a = new CurrencyPair("usd","eur");
        CurrencyPair b = new CurrencyPair("USD","EUR");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }
}
