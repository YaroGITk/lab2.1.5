import ru.model.ExchangeRate;
import org.junit.jupiter.api.*;
import ru.repository.implement.InMemoryExchangeRepository;
import ru.service.ExchangeRateService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ExchangeRateServiceTest {
    private ExchangeRateService service;

    @BeforeEach
    void setUp() {
        service = new ExchangeRateService(new InMemoryExchangeRepository());
    }

    @Test
    void addAndList() {
        service.add(new ExchangeRate("USD","EUR", 1.1, LocalDate.of(2024, 1, 1)));
        assertEquals(1, service.list().size());
    }

    @Test
    void deleteByUiIndex_ok() {
        service.add(new ExchangeRate("USD","EUR", 1.1, LocalDate.of(2024, 1, 1)));
        ExchangeRate removed = service.deleteByUiIndex(1);
        assertEquals("USD", removed.getCurrency1());
        assertTrue(service.list().isEmpty());
    }

    @Test
    void deleteByUiIndex_bounds() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteByUiIndex(0));
        assertThrows(IllegalArgumentException.class, () -> service.deleteByUiIndex(2));
    }
}
