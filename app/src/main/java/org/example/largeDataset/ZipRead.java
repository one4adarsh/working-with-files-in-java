package org.example.largeDataset;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ZipRead {
    public static void readZip() throws IOException {
        Path zipFilePath = Paths.get("app/src/main/java/org/example/zip/data/data.zip");

        ZipFile zipFile = new ZipFile(zipFilePath.toFile());

        var entries = zipFile.entries();

        System.out.println("readZip:");
        while (entries.hasMoreElements()) {
            // Retrieve the next entry from the ZIP file
            ZipEntry entry = entries.nextElement();

            // Display the name of the file inside the ZIP archive
            System.out.println("File Name: " + entry.getName());
        }
        System.out.println();

        zipFile.close();
    }

    public static void readFileWithinZip() throws IOException {
        Path zipFilePath = Paths.get("app/src/main/java/org/example/zip/data/data.zip");

        ZipFile zipFile = new ZipFile(zipFilePath.toFile());

        ZipEntry entry = zipFile.getEntry("data/file-read-example.txt");

        if (entry != null) {
            InputStream stream = zipFile.getInputStream(entry);
            Scanner scanner = new Scanner(stream, StandardCharsets.UTF_8);

            System.out.println("readFileWithinZip:");
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }

            scanner.close();
            stream.close();
        } else {
            System.out.println("File data/file-read-example.txt not found");
        }

        zipFile.close();
    }

    public static void main(String[] args) throws IOException {
        readZip();
        readFileWithinZip();
    }
}
