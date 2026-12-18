package tasks.t09worker;

import java.util.function.Consumer;

public final class Worker {
    public interface Source {
        String take() throws InterruptedException;
    }

    // Условие и подсказка в README.md этого пакета.
    public int process(int limit, Source source, Consumer<String> handler) {
        throw new UnsupportedOperationException("TODO");
    }
}
