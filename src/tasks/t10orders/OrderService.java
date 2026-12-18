package tasks.t10orders;

import java.io.IOException;
import java.util.Optional;

public final class OrderService {
    public record Order(String title) {}

    public interface Orders {
        Optional<Order> find(long id) throws IOException;
    }

    public static final class OrderMissing extends RuntimeException {}

    public static final class StoreUnavailable extends RuntimeException {
        public StoreUnavailable(IOException cause) { super(cause); }
    }

    private final Orders orders;

    public OrderService(Orders orders) {
        this.orders = orders;
    }

    public Order find(long id) {
        throw new UnsupportedOperationException("TODO");
    }
}
