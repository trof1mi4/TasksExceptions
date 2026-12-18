package tasks.t08delivery;

import tasks.Checks;
import java.io.*;
import java.net.SocketTimeoutException;
import java.util.*;
import tasks.t08delivery.Delivery.*;

import static tasks.Checks.*;

public final class Tests {
    public static void run(Checks checks) {
        System.out.println("\n08 · Повторная доставка уведомления");
        checks.test("Успех сразу", () -> {
            Delivery delivery = new Delivery(); List<String> calls = new ArrayList<>();
            SocketTimeoutException timeout = new SocketTimeoutException();
            delivery.send("A", calls::add);
            eq(List.of("A"),calls);
        });
        checks.test("Повтор с тем же ключом", () -> {
            Delivery delivery = new Delivery(); List<String> calls = new ArrayList<>();
            SocketTimeoutException timeout = new SocketTimeoutException();
            delivery.send("B", k -> { calls.add(k); if (calls.size()==1) throw timeout; });
            eq(List.of("B","B"),calls);
        });
        checks.test("Постоянный отказ", () -> {
            Delivery delivery = new Delivery(); List<String> calls = new ArrayList<>();
            SocketTimeoutException timeout = new SocketTimeoutException();
            IOException io = new IOException();
            same(io,expect(IOException.class, () -> delivery.send("C", k -> { calls.add(k); throw io; })));
            eq(1,calls.size());
        });
        checks.test("Разные отказы", () -> {
            Delivery delivery = new Delivery(); List<String> calls = new ArrayList<>();
            SocketTimeoutException timeout = new SocketTimeoutException();
            IOException io = new IOException();
            same(io,expect(IOException.class, () -> delivery.send("D", k -> { calls.add(k); throw calls.size()==1 ? timeout : io; })));
            eq(2,calls.size());
            eq(1,io.getSuppressed().length);
            same(timeout,io.getSuppressed()[0]);
        });
        checks.test("Повторный тайм-аут", () -> {
            Delivery delivery = new Delivery(); List<String> calls = new ArrayList<>();
            SocketTimeoutException timeout = new SocketTimeoutException();
            same(timeout,expect(SocketTimeoutException.class, () -> delivery.send("E", k -> { calls.add(k); if (calls.size()>2) throw new AssertionError(); throw timeout; })));
            eq(2,calls.size());
            eq(0,timeout.getSuppressed().length);
        });
    }
}
