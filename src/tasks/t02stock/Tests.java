package tasks.t02stock;

import tasks.Checks;
import tasks.t02stock.Stock.*;

import static tasks.Checks.*;

public final class Tests {
    public static void run(Checks checks) {
        System.out.println("\n02 · Резерв на складе");
        checks.test("Последовательные резервы", () -> {
            Stock s = new Stock(7);
            s.reserve(3);
            eq(4, s.available());
            s.reserve(4);
            eq(0, s.available());
        });
        checks.test("Неверный запрос", () -> {
            Stock s = new Stock(2); for (int n : new int[]{0,-1}) expect(IllegalArgumentException.class, () -> s.reserve(n));
            eq(2, s.available());
        });
        checks.test("Нехватка после резерва", () -> {
            Stock s = new Stock(5);
            s.reserve(2);
            Shortage e = expect(Shortage.class, () -> s.reserve(4));
            eq(4, e.requested);
            eq(3, e.available);
            eq(3, s.available());
        });
        checks.test("Пустой склад", () -> {
            Stock s = new Stock(0);
            expect(Shortage.class, () -> s.reserve(1));
            eq(0, s.available());
        });
    }
}
