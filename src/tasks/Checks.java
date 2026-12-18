package tasks;

import java.util.Objects;

public final class Checks {
    private int total;
    private int passed;

    @FunctionalInterface
    public interface Action {
        void run() throws Exception;
    }

    public void test(String name, Action action) {
        total++;
        try {
            action.run();
            passed++;
            System.out.println("  + " + name);
        } catch (Exception | AssertionError failure) {
            System.out.println("  - " + name + " → " + failure);
            for (StackTraceElement frame : failure.getStackTrace()) {
                if (frame.getClassName().startsWith("tasks.t")) {
                    System.out.println("    " + frame);
                    break;
                }
            }
        }
    }

    public boolean summary() {
        System.out.printf("%nПройдено %d из %d. Осталось %d.%n", passed, total, total - passed);
        return total == passed;
    }

    public static void eq(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError("Ожидалось <" + expected + ">, получено <" + actual + ">");
        }
    }

    public static void same(Object expected, Object actual) {
        if (expected != actual) throw new AssertionError("Ожидался тот же объект: " + expected + ", получено: " + actual);
    }

    public static void contains(Throwable error, String value) {
        if (error.getMessage() == null || !error.getMessage().contains(value)) {
            throw new AssertionError("В сообщении отсутствует «" + value + "»: " + error);
        }
    }

    public static <T extends Exception> T expect(Class<T> type, Action action) {
        try {
            action.run();
        } catch (Exception e) {
            if (type.isInstance(e)) return type.cast(e);
            throw new AssertionError("Ожидалось " + type.getSimpleName() + ", получено " + e, e);
        }
        throw new AssertionError("Метод завершился без ожидаемого " + type.getSimpleName());
    }
}
