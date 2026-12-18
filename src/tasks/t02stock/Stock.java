package tasks.t02stock;

public final class Stock {
    private int available;

    public Stock(int available) {
        if (available < 0) throw new IllegalArgumentException();
        this.available = available;
    }

    public int available() { return available; }

    public static final class Shortage extends RuntimeException {
        public final int requested;
        public final int available;

        public Shortage(int requested, int available) {
            super("Запрошено " + requested + ", доступно " + available);
            this.requested = requested;
            this.available = available;
        }
    }

    // Условие и подсказка в README.md этого пакета.
    public void reserve(int quantity) {
        throw new UnsupportedOperationException("TODO");
    }
}
