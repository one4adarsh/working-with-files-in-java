package org.example.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entity.json.Company;
import org.example.entity.json.Department;
import org.example.entity.json.Employee;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class JsonParse {
    public static void parseJson() throws IOException {
        Path filePath = Paths.get("app/src/main/java/org/example/json/data/json-parse-example.json");
        String json = Files.readString(filePath);

        ObjectMapper objectMapper = new ObjectMapper();
        Company company = objectMapper.readValue(json, Company.class);

        int totalExperience = 0;
        int employeeCount = 0;

        for (Department department : company.getDepartments()) {
            // Loop through each employee in the department
            for (Employee employee : department.getEmployees()) {
                totalExperience += employee.getExperience();
                employeeCount++;
            }
        }

        System.out.println("parseJson:");
        if (employeeCount > 0) {
            double averageExperience = (double) totalExperience / employeeCount;
            System.out.println("Average Employees' Experience: " + averageExperience + " years");
        } else {
            System.out.println("No employees found.");
        }
    }

    public static void main(String[] args) throws IOException {
        parseJson();
    }
}
