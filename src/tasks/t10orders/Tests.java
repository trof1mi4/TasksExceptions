package tasks.t10orders;

import tasks.Checks;
import java.io.*;
import java.util.*;
import tasks.t10orders.OrderEndpoint.*;
import tasks.t10orders.OrderService.*;

import static tasks.Checks.*;

public final class Tests {
    private static OrderEndpoint endpoint(Orders orders) {
        return new OrderEndpoint(new OrderService(orders));
    }

    public static void run(Checks checks) {
        System.out.println("\n10 · Выдача заказа по слоям");
        checks.test("Сервис проверяет id", () -> {
            Orders broken = id -> { throw new AssertionError("Лишний запрос"); };
            for (long id : new long[]{0,-1}) expect(IllegalArgumentException.class, () -> new OrderService(broken).find(id));
        });
        checks.test("Сервис различает отказы", () -> {
            Orders broken = id -> { throw new AssertionError("Лишний запрос"); };
            expect(OrderMissing.class, () -> new OrderService(id -> Optional.empty()).find(1)); IOException io = new IOException();
            same(io,expect(StoreUnavailable.class, () -> new OrderService(id -> { throw io; }).find(2)).getCause());
        });
        checks.test("Ответ 200", () -> {
            Orders broken = id -> { throw new AssertionError("Лишний запрос"); };
            int[] calls = {0};
            eq(new Reply(200,"Книга"), endpoint(id -> { calls[0]++;
            eq(42L,id); return Optional.of(new Order("Книга")); }).get("42"));
            eq(1,calls[0]);
        });
        checks.test("Ответ 400", () -> {
            Orders broken = id -> { throw new AssertionError("Лишний запрос"); };
            for (String s : new String[]{null," 4","abc","0","-1","9223372036854775808"}) eq(new Reply(400,"Некорректный номер"),endpoint(broken).get(s));
        });
        checks.test("Ответы 404 и 503", () -> {
            Orders broken = id -> { throw new AssertionError("Лишний запрос"); };
            eq(new Reply(404,"Заказ не найден"),endpoint(id -> Optional.empty()).get("3"));
            eq(new Reply(503,"Попробуйте позже"),endpoint(id -> { throw new IOException("secret"); }).get("5"));
        });
        checks.test("Неожиданный дефект", () -> {
            Orders broken = id -> { throw new AssertionError("Лишний запрос"); };
            for (var bug : List.of(new IllegalArgumentException(), new NumberFormatException(), new IllegalStateException())) same(bug,expect(RuntimeException.class, () -> endpoint(id -> { throw bug; }).get("7")));
        });
    }
}
