package tasks.t09worker;

import tasks.Checks;
import java.util.*;
import tasks.t09worker.Worker.*;

import static tasks.Checks.*;

public final class Tests {
    public static void run(Checks checks) {
        System.out.println("\n09 · Остановка обработчика очереди");
        checks.test("Лимит", () -> {
            Worker worker = new Worker(); List<String> seen = new ArrayList<>();
            int[] reads = {0};
            eq(2,worker.process(2, () -> "m" + ++reads[0], seen::add));
            eq(List.of("m1","m2"),seen);
            eq(2,reads[0]);
            eq(false,Thread.currentThread().isInterrupted());
        });
        checks.test("Ноль и отрицательное значение", () -> {
            Worker worker = new Worker(); List<String> seen = new ArrayList<>();
            int[] reads = {0};
            Source source = () -> { throw new AssertionError("Лишнее чтение"); };
            eq(0,worker.process(0,source,seen::add));
            expect(IllegalArgumentException.class, () -> worker.process(-1,source,seen::add));
        });
        checks.test("Прерывание в середине", () -> {
            Worker worker = new Worker(); List<String> seen = new ArrayList<>();
            int[] reads = {0};
            try {
                eq(1,worker.process(4, () -> { if (++reads[0]==2) throw new InterruptedException(); return "ok"; }, seen::add));
                eq(true,Thread.currentThread().isInterrupted()); eq(2,reads[0]); eq(List.of("ok"),seen);
            } finally { Thread.interrupted(); }
        });
        checks.test("Прерывание сразу", () -> {
            Worker worker = new Worker(); List<String> seen = new ArrayList<>();
            int[] reads = {0};
            try { eq(0,worker.process(1, () -> { throw new InterruptedException(); },seen::add));
            eq(true,Thread.currentThread().isInterrupted());
            eq(List.of(),seen); } finally { Thread.interrupted(); }
        });
        checks.test("Ошибка обработки", () -> {
            Worker worker = new Worker(); List<String> seen = new ArrayList<>();
            int[] reads = {0};
            var bug = new IllegalStateException();
            same(bug,expect(IllegalStateException.class, () -> worker.process(3, () -> "x", m -> { throw bug; })));
        });
    }
}
