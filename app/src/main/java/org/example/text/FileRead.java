package org.example.text;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileRead {

    public static void readEntireFile() throws IOException {
        Path filePath = Paths.get("app/src/main/java/org/example/text/data/file-read-example.txt");

        String content = Files.readString(filePath);

        System.out.println("readEntireFile: \n" + content);
        System.out.println();
    }

    public static void readLineByLine() throws IOException {
        Path filePath = Paths.get("app/src/main/java/org/example/text/data/file-read-example.txt");

        List<String> lines = Files.readAllLines(filePath);

        System.out.println("readLineByLine: ");
        int count = 0;
        for (String line : lines) {
            System.out.println("line #" + count + ": " + line);
            count++;
        }
        System.out.println();
    }

    public static void readCharsWithFileReader() throws IOException {
        Path filePath = Paths.get("app/src/main/java/org/example/text/data/file-read-example-file-reader.txt");

        FileReader reader = new FileReader(filePath.toFile());

        int charInt;
        int charactersToRead = 28;

        System.out.println("readWithFileReader: reading first " + charactersToRead + " characters:");
        while (charactersToRead > 0 && (charInt = reader.read()) != -1) {
            // Cast the integer to a character and output it
            System.out.print((char) charInt);
            charactersToRead--;
        }

        System.out.println("\n\n...continuing to read the rest of the file...\n");
        while ((charInt = reader.read()) != -1) {
            // Cast the integer to a character and output it
            System.out.print((char) charInt);
            charactersToRead--;
        }
        reader.close();
        System.out.println();
    }

    public static void main(String[] args) throws IOException {
        readEntireFile();
        readLineByLine();
        readCharsWithFileReader();
    }
}
