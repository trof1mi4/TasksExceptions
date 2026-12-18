package tasks.t05config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public final class Banner {
    public interface TextReader {
        String read(Path path) throws IOException;
    }

    public String load(Path path) throws IOException {
        return load(path, Files::readString);
    }

    // Условие и подсказка в README.md этого пакета.
    public String load(Path path, TextReader reader) throws IOException {
        throw new UnsupportedOperationException("TODO");
    }
}
