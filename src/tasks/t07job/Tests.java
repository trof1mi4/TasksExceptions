package tasks.t07job;

import tasks.Checks;
import java.util.*;
import tasks.t07job.JobRunner.*;

import static tasks.Checks.*;

public final class Tests {
    private record TestGate(List<String> events, boolean free, RuntimeException failure) implements Gate {
        public boolean tryAcquire() {
            events.add("acquire");
            if (failure != null) throw failure;
            return free;
        }

        public void release() { events.add("release"); }
    }

    public static void run(Checks checks) {
        System.out.println("\n07 · Блокировка фоновой задачи");
        checks.test("Успех и порядок", () -> {
            JobRunner runner = new JobRunner();
            List<String> events = new ArrayList<>();
            eq(true,runner.run(new TestGate(events,true,null), () -> events.add("run")));
            eq(List.of("acquire","run","release"),events);
        });
        checks.test("Занятая блокировка", () -> {
            JobRunner runner = new JobRunner();
            List<String> events = new ArrayList<>();
            eq(false,runner.run(new TestGate(events,false,null), () -> events.add("run")));
            eq(List.of("acquire"),events);
        });
        checks.test("Ошибка работы", () -> {
            JobRunner runner = new JobRunner();
            List<String> events = new ArrayList<>();
            var bug = new IllegalStateException();
            same(bug,expect(IllegalStateException.class, () -> runner.run(new TestGate(events,true,null), () -> { events.add("run"); throw bug; })));
            eq(List.of("acquire","run","release"),events);
        });
        checks.test("Ошибка захвата", () -> {
            JobRunner runner = new JobRunner();
            List<String> events = new ArrayList<>();
            var bug = new IllegalArgumentException();
            same(bug,expect(IllegalArgumentException.class, () -> runner.run(new TestGate(events,false,bug), () -> events.add("run"))));
            eq(List.of("acquire"),events);
        });
    }
}
