package tasks.t04importer;

import tasks.Checks;
import java.time.LocalDate;
import java.util.*;
import tasks.t04importer.ShipmentImport.*;

import static tasks.Checks.*;

public final class Tests {
    public static void run(Checks checks) {
        System.out.println("\n04 · Импорт отправлений");
        checks.test("Пустой файл", () -> {
            ShipmentImport importer = new ShipmentImport();
            eq(new Batch(List.of(), List.of()), importer.read(List.of()));
        });
        checks.test("Две ошибки и успешное продолжение", () -> {
            ShipmentImport importer = new ShipmentImport();
            eq(new Batch(List.of(new Shipment(42, LocalDate.of(2024,2,29))), List.of(1,2)), importer.read(List.of("a,2024-01-01","1,2025-02-29"," 42 , 2024-02-29 ")));
        });
        checks.test("Структура и знак", () -> {
            ShipmentImport importer = new ShipmentImport();
            eq(new Batch(List.of(), List.of(1,2,3,4,5,6)), importer.read(List.of("", "1,", "1,2026-01-01,", "0,2026-01-01", "-1,2026-01-01", "x,y")));
        });
        checks.test("Повторы", () -> {
            ShipmentImport importer = new ShipmentImport();
            String row = "8,2026-01-01"; Shipment item = new Shipment(8, LocalDate.of(2026,1,1));
            eq(new Batch(List.of(item,item), List.of(2)), importer.read(List.of(row,"bad",row)));
        });
    }
}
