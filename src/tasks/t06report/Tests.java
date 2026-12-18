package tasks.t06report;

import tasks.Checks;
import java.io.*;

import static tasks.Checks.*;

public final class Tests {
    private static final class Probe extends BufferedReader {
        int reads, closes;
        final IOException readError, closeError;

        Probe(String data, IOException readError, IOException closeError) {
            super(new StringReader(data));
            this.readError = readError;
            this.closeError = closeError;
        }

        @Override public String readLine() throws IOException {
            reads++;
            if (readError != null) throw readError;
            return super.readLine();
        }

        @Override public void close() throws IOException {
            closes++;
            super.close();
            if (closeError != null) throw closeError;
        }
    }

    public static void run(Checks checks) {
        System.out.println("\n06 · Закрытие отчёта");
        checks.test("Только первая строка", () -> {
            Report report = new Report();
            Probe p = new Probe("id\nnext",null,null);
            eq("id",report.header(p));
            eq(1,p.closes);
            eq(1,p.reads);
        });
        checks.test("Пустая строка и конец файла", () -> {
            Report report = new Report();
            eq("",report.header(new Probe("\n",null,null)));
            Probe p = new Probe("",null,null);
            expect(EOFException.class, () -> report.header(p));
            eq(1,p.closes);
        });
        checks.test("Отказ закрытия", () -> {
            Report report = new Report();
            IOException close = new IOException();
            Probe p = new Probe("id",null,close);
            same(close,expect(IOException.class, () -> report.header(p)));
            eq(1,p.closes);
        });
        checks.test("Двойной отказ", () -> {
            Report report = new Report();
            IOException read = new IOException("read"), close = new IOException("close");
            Probe p = new Probe("",read,close);
            same(read,expect(IOException.class, () -> report.header(p)));
            eq(1,p.closes);
            eq(1,read.getSuppressed().length);
            same(close,read.getSuppressed()[0]);
        });
    }
}
