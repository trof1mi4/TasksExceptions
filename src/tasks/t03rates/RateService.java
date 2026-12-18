package tasks.t03rates;

import java.io.IOException;
import java.math.BigDecimal;

public final class RateService {
    public interface RateSource {
        BigDecimal fetch(String currency) throws IOException;
    }

    // Условие и подсказка в README.md этого пакета.
    public BigDecimal rate(String currency, RateSource source) {
        throw new UnsupportedOperationException("TODO");
    }
}
