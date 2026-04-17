package org.example.text;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class FileWrite {
    public static void writeToFile() throws IOException {
        Path outputPath = Paths.get("app/src/main/java/org/example/text/data/file-write-example.txt");

        String initialContent = "Hello, World!\nThis is a new line of text.\n";
        Files.write(outputPath, initialContent.getBytes());

        System.out.println("Text written to " + outputPath + " using 'write' mode.\n");
    }

    public static void appendToFile() throws IOException {
        Path outputPath = Paths.get("app/src/main/java/org/example/text/data/file-write-example.txt");

        String additionalContent = "Appending another line of text.\n";
        Files.write(outputPath, additionalContent.getBytes(), StandardOpenOption.APPEND);

        System.out.println("Text appended to " + outputPath + " using 'append' mode.\n");
    }

    public static void main(String[] args) throws IOException {
        writeToFile();
        appendToFile();
    }
}
