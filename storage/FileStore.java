package storage;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileStore {

    private static final String FILE = "storage/words.txt";

    public static List<String> loadWords() {
        try {
            if (!Files.exists(Path.of(FILE)))
                Files.createFile(Path.of(FILE));

            return Files.readAllLines(Path.of(FILE));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void saveWord(String word) {
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(FILE, true))) {
            bw.write(word);
            bw.newLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
