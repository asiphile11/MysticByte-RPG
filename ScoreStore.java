package za.eduvos.mysticbyte.rpg;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * Simple text-based persistence of scores: name,score lines.
 */
public class ScoreStore {
    private final Path file;

    public ScoreStore(String fileName) {
        this.file = Paths.get(fileName);
    }

    public void appendScore(String name, int score) {
        try {
            if (Files.notExists(file)) {
                Files.createFile(file);
            }
            String line = name + "," + score + System.lineSeparator();
            Files.write(file, line.getBytes(StandardCharsets.UTF_8),
                        StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("[WARN] Could not save score: " + e.getMessage());
        }
    }

    public Optional<Integer> lastScoreFor(String name) {
        if (Files.notExists(file)) return Optional.empty();
        Integer last = null;
        try (BufferedReader br = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2 && parts[0].equalsIgnoreCase(name)) {
                    try {
                        last = Integer.parseInt(parts[1].trim());
                    } catch (NumberFormatException ignored) { }
                }
            }
        } catch (IOException ignored) { }
        return Optional.ofNullable(last);
    }
}
