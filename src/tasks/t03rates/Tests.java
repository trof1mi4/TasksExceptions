package tasks.t03rates;

import tasks.Checks;
import java.io.*;
import java.math.BigDecimal;
import tasks.t03rates.RateService.*;

import static tasks.Checks.*;

public final class Tests {
    private static void checkedDomain(Class<?> type) {
        if (!Exception.class.isAssignableFrom(type) || RuntimeException.class.isAssignableFrom(type)
                || IOException.class.isAssignableFrom(type) || !type.getPackageName().equals(Tests.class.getPackageName())) {
            throw new AssertionError("Ожидалось собственное checked-исключение, получено " + type);
        }
    }

    public static void run(Checks checks) {
        System.out.println("\n03 · Недоступный курс валют");
        checks.test("Успешный ответ", () -> {
            RateService service = new RateService();
            eq(new BigDecimal("92.31"), service.rate("USD", c -> { eq("USD", c); return new BigDecimal("92.31"); }));
        });
        checks.test("Контракт метода", () -> {
            RateService service = new RateService();
            Class<?>[] types = RateService.class.getMethod("rate", String.class, RateSource.class).getExceptionTypes();
            eq(1, types.length);
            checkedDomain(types[0]);
        });
        checks.test("Причина и валюта", () -> {
            RateService service = new RateService();
            IOException io = new IOException("offline");
            Exception e = expect(Exception.class, () -> service.rate("EUR", c -> { throw io; }));
            checkedDomain(e.getClass());
            same(io, e.getCause());
            contains(e, "EUR");
        });
        checks.test("Дефект адаптера", () -> {
            RateService service = new RateService();
            var bug = new IllegalStateException();
            same(bug, expect(IllegalStateException.class, () -> service.rate("JPY", c -> { throw bug; })));
        });
    }
}
