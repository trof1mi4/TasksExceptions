package tasks.t08delivery;

import java.io.IOException;
import java.net.SocketTimeoutException;

public final class Delivery {
    public interface Gateway {
        void send(String key) throws IOException;
    }

    // Условие и подсказка в README.md этого пакета.
    public void send(String key, Gateway gateway) throws IOException {
        throw new UnsupportedOperationException("TODO");
    }
}
