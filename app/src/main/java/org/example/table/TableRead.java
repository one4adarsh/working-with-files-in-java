package org.example.table;

import org.example.entity.table.Person;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;

public class TableRead {
    public static void readTable() throws IOException {
        Path filePath = Paths.get("app/src/main/java/org/example/table/data/table-read-example.txt");

        List<String> lines = Files.readAllLines(filePath);

        List<int[]> data = new ArrayList<>();
        for (String line : lines) {
            String[] tokens = line.split(" ");
            int[] nums = new int[tokens.length];

            for (int i = 0; i < tokens.length; i++) {
                nums[i] = Integer.parseInt(tokens[i]);
            }
            data.add(nums);
        }

        System.out.println("readTable:");
        for (int[] row : data) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void readTableText() throws IOException {
        Path filePath = Paths.get("app/src/main/java/org/example/table/data/table-read-example-text.txt");

        List<String> lines = Files.readAllLines(filePath);
        lines.remove(0);

        List<Person> people = new ArrayList<>();
        for (String line : lines) {
            String[] tokens = line.split("\\s+");
            people.add(new Person(tokens[0], Integer.parseInt(tokens[1]), tokens[2]));
        }

        System.out.println("readTableText:");
        for (Person person : people) {
            System.out.println("Name: " + person.name + "\t, Age: " + person.age + "\t, Occupation: " + person.occupation);
        }
        System.out.println();
    }

    public static void readCSV() throws IOException {
        Path filePath = Paths.get("app/src/main/java/org/example/table/data/table-read-example.csv");

        CsvMapper csvMapper = new CsvMapper();
        CsvSchema schema = CsvSchema.emptySchema().withHeader();

        List<Map<String, String>> data;

        MappingIterator<Map<String, String>> iterator = csvMapper
                .readerFor(Map.class)          // Read rows as Map
                .with(schema)                  // Use header schema
                .readValues(filePath.toFile()); // Read CSV file

        data = iterator.readAll();

        System.out.println("readCSV:");
        for (Map<String, String> row : data) {
            System.out.println(row);
        }
        System.out.println();
    }

    public static void main(String[] args) throws IOException {
        readTable();
        readTableText();
        readCSV();
    }
}
