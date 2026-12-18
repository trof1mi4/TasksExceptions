package tasks.t10orders;

import tasks.t10orders.OrderService.*;

public final class OrderEndpoint {
    public record Reply(int status, String body) {}

    private final OrderService service;

    public OrderEndpoint(OrderService service) {
        this.service = service;
    }

    // Условие и подсказка в README.md этого пакета.
    public Reply get(String rawId) {
        throw new UnsupportedOperationException("TODO");
    }
}
