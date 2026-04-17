package org.example.table;

import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import org.example.entity.table.Person;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class TableWrite {
    public static void writeTableText() throws IOException {
        List<Person> data = Arrays.asList(
                new Person("John", 28, "Engineer"),
                new Person("Alice", 34, "Doctor"),
                new Person("Bobby", 23, "Artist")
        );

        Path outputTxtFilePath = Paths.get("app/src/main/java/org/example/table/data/table-write-example.txt");
        BufferedWriter writer = new BufferedWriter(new FileWriter(outputTxtFilePath.toFile()));

        writer.write("Name\tAge\tOccupation\n");

        for (Person person : data) {
            // Write the Person object as a tab-delimited line
            writer.write(String.format("%s\t%s\t%s\n", person.name, person.age, person.occupation));
        }

        writer.close();
    }

    public static void writeTableCsv() throws IOException {
        List<Person> data = Arrays.asList(
                new Person("John", 28, "Engineer"),
                new Person("Alice", 34, "Doctor"),
                new Person("Bobby", 23, "Artist")
        );

        Path outputCsvFilePath = Paths.get("app/src/main/java/org/example/table/data/table-write-example.csv");

        CsvMapper csvMapper = new CsvMapper();
        CsvSchema schema = csvMapper.schemaFor(Person.class).withHeader();

        csvMapper.writer(schema).writeValue(outputCsvFilePath.toFile(), data);
    }

    public static void main(String[] args) throws IOException {
        writeTableText();
        writeTableCsv();
    }
}
