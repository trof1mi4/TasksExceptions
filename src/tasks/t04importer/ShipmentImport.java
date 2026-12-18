package tasks.t04importer;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public final class ShipmentImport {
    public record Shipment(int id, LocalDate date) {}
    public record Batch(List<Shipment> accepted, List<Integer> rejected) {}

    // Условие и подсказка в README.md этого пакета.
    public Batch read(List<String> rows) {
        throw new UnsupportedOperationException("TODO");
    }
}
