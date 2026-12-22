package com.parabox.factory;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public final class LevelCatalog {
    private static final Pattern LEVEL_FILE = Pattern.compile("level(\\d+)\\.txt");

    public List<LevelEntry> discover(Path directory) {
        if (!Files.isDirectory(directory)) {
            throw new IllegalStateException("Level directory not found: " + directory);
        }

        try (Stream<Path> paths = Files.list(directory)) {
            return paths
                    .filter(Files::isRegularFile)
                    .map(path -> toLevelEntry(directory, path))
                    .filter(entry -> entry != null)
                    .sorted(Comparator.comparingInt(LevelEntry::number))
                    .toList();
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read levels from: " + directory, e);
        }
    }

    private LevelEntry toLevelEntry(Path directory, Path path) {
        Matcher matcher = LEVEL_FILE.matcher(path.getFileName().toString());
        if (!matcher.matches()) {
            return null;
        }

        int number = Integer.parseInt(matcher.group(1));
        return new LevelEntry(number, directory.resolve(path.getFileName()));
    }
}
