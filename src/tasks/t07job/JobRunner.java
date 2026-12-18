package tasks.t07job;

public final class JobRunner {
    public interface Gate {
        boolean tryAcquire();
        void release();
    }

    // Условие и подсказка в README.md этого пакета.
    public boolean run(Gate gate, Runnable job) {
        throw new UnsupportedOperationException("TODO");
    }
}
