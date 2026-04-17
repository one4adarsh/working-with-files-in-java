package org.example.largeDataset;

import com.fasterxml.jackson.databind.SequenceWriter;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BatchWrite {
    public static void batchWrite() throws IOException {
        Path filePath = Paths.get("app/src/main/java/org/example/zip/data/batch-write-example.csv");

        // Configuration for the batches
        int numBatches = 5;       // Number of batches to write
        int batchSize = 200;      // Number of rows per batch
        int numColumns = 10;      // Number of columns in each row

        Random random = new Random();  // Random generator for sample data

        CsvMapper csvMapper = new CsvMapper();
        CsvSchema schema = CsvSchema.emptySchema().withoutHeader();

        File file = filePath.toFile();

        SequenceWriter writer = csvMapper.writer(schema).writeValues(file);

        System.out.println("batchWrite:");
        for (int batch = 0; batch < numBatches; batch++) {
            List<double[]> rows = new ArrayList<>();

            for (int i = 0; i < batchSize; i++) {
                double[] row = new double[numColumns];
                for (int j = 0; j < numColumns; j++) {
                    row[j] = random.nextDouble();
                }
                rows.add(row);
            }

            writer.writeAll(rows);
            System.out.println("written batch " + (batch + 1) + " to " + filePath);
        }
        System.out.println();

        writer.close();

        long lineCount = Files.lines(filePath).count();
        System.out.println("file " + filePath + " has " + lineCount + " lines.");
    }

    public static void main(String[] args) throws IOException {
        batchWrite();
    }
}
