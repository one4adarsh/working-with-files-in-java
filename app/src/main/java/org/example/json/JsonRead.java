package org.example.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class JsonRead {
    public static void readJson() throws IOException {
        Path filePath = Paths.get("app/src/main/java/org/example/json/data/json-read-example.json");

        String jsonString = Files.readString(filePath);

        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode rootNode = objectMapper.readTree(jsonString);

        String prettyJson = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(rootNode);

        System.out.println("readJson:");
        System.out.println(prettyJson);
    }

    public static void accessJson() {
        Path filePath = Paths.get("app/src/main/java/org/example/json/data/json-read-example.json");

        ObjectMapper objectMapper = new ObjectMapper();

        try {
            String jsonString = Files.readString(filePath);

            JsonNode rootNode = objectMapper.readTree(jsonString);

            System.out.println("accessJson:");
            String schoolName = rootNode.path("school").asText();
            System.out.println("school: " + schoolName);

            String city = rootNode.path("location").path("city").asText();
            System.out.println("location.city: " + city);
            String state = rootNode.path("location").path("state").asText();
            System.out.println("location.state: " + state);

            String secondStudentName = rootNode.path("students").get(1).path("name").asText();
            System.out.println("students[1].name: " + secondStudentName);
            String secondStudentAge = rootNode.path("students").get(1).path("age").asText();
            System.out.println("students[1].age: " + secondStudentAge);
            String secondStudentGrade = rootNode.path("students").get(1).path("grade").asText();
            System.out.println("students[1].grade: " + secondStudentGrade);

            if (rootNode.path("students").get(1).path("name").isMissingNode()) {
                System.out.println("Parsed data for the second student's name is missing. Please check JSON content.");
            }
        } catch (IOException e) {
            System.err.println("An error occurred while parsing the JSON: " + e.getMessage());
        }
    }

    public static void main(String[] args) throws IOException {
        readJson();
        accessJson();
    }
}
