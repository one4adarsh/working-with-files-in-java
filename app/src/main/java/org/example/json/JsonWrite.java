package org.example.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entity.json.Event;
import org.example.entity.json.Participant;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class JsonWrite {
    public static void writeJson() throws IOException {
        Event event = new Event("Science Fair", "2023-05-25", List.of(
                new Participant("Alex", "Volcano Model"),
                new Participant("Jordan", "Robotics"),
                new Participant("Taylor", "Solar System")
        ));

        ObjectMapper objectMapper = new ObjectMapper();

        String jsonString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(event);

        Path outputFilePath = Paths.get("app/src/main/java/org/example/json/data/json-write-example.json");
        Files.write(outputFilePath, jsonString.getBytes());
    }

    public static void main(String[] args) throws IOException {
        writeJson();
    }
}
