package tasks.t05config;

import tasks.Checks;
import java.io.*;
import java.nio.file.*;
import java.util.*;

import static tasks.Checks.*;

public final class Tests {
    public static void run(Checks checks) {
        System.out.println("\n05 · Необязательный баннер");
        checks.test("Настоящий файл UTF-8", () -> {
            Banner banner = new Banner();
            Path path = Path.of("banner.txt");
            Path file = Files.createTempFile("banner", ".txt");
            try { Files.writeString(file, " Привет\nмир  ");
            eq("Привет\nмир", banner.load(file)); } finally { Files.deleteIfExists(file); }
        });
        checks.test("Отсутствующий файл", () -> {
            Banner banner = new Banner();
            Path path = Path.of("banner.txt");
            eq("Добро пожаловать", banner.load(path, p -> { throw new NoSuchFileException(p.toString()); }));
        });
        checks.test("Пустой файл и один вызов", () -> {
            Banner banner = new Banner();
            Path path = Path.of("banner.txt");
            int[] calls = {0};
            eq("", banner.load(path, p -> { eq(path,p); calls[0]++; return " "; }));
            eq(1,calls[0]);
        });
        checks.test("Нет доступа и прочие сбои", () -> {
            Banner banner = new Banner();
            Path path = Path.of("banner.txt");
            for (IOException io : List.of(new AccessDeniedException("banner"), new IOException())) same(io, expect(IOException.class, () -> banner.load(path, p -> { throw io; })));
        });
    }
}
