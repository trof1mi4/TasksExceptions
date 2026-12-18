package tasks.t01page;

import tasks.Checks;
import java.util.*;

import static tasks.Checks.*;

public final class Tests {
    public static void run(Checks checks) {
        System.out.println("\n01 · Размер страницы каталога");
        checks.test("Пропущенный параметр", () -> {
            PageRequest p = new PageRequest();
            eq(20, p.parse(null));
            eq(20, p.parse(" \t"));
            eq(20, p.parse(""));
        });
        checks.test("Границы включены", () -> {
            PageRequest p = new PageRequest();
            eq(1, p.parse(" 1 "));
            eq(100, p.parse("100"));
            eq(37, p.parse("37"));
        });
        checks.test("Выход за диапазон", () -> {
            PageRequest p = new PageRequest();
            for (String s : List.of("0", "-2", "101")) contains(expect(IllegalArgumentException.class, () -> p.parse(s)), s);
        });
        checks.test("Нечисловое значение и переполнение", () -> {
            PageRequest p = new PageRequest();
            for (String s : List.of("abc", "2147483648")) contains(expect(IllegalArgumentException.class, () -> p.parse(s)), s);
        });
    }
}
