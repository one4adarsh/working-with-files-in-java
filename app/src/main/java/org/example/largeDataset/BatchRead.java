package org.example.largeDataset;

import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import org.example.entity.largeDataset.Car;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class BatchRead {
    public static void batchRead() throws IOException {
        String[] filenames = {"batch-read-example-1.csv", "batch-read-example-2.csv", "batch-read-example-3.csv"};
        ArrayList<Car> carData = new ArrayList<>();

        CsvMapper csvMapper = new CsvMapper();
        CsvSchema csvSchema = CsvSchema.emptySchema().withHeader(); // use first row as header

        for (String filename : filenames) {
            // Create a File object for the current CSV file
            File csvFile = new File("app/src/main/java/org/example/largeDataset/data/" + filename);

            // Create a MappingIterator to iterate over the car records
            MappingIterator<Car> carIterator = csvMapper.readerFor(Car.class)
                    .with(csvSchema)
                    .readValues(csvFile);

            // Add each car record to the ArrayList
            while (carIterator.hasNext()) {
                Car car = carIterator.next();
                carData.add(car);
            }
        }

        if (!carData.isEmpty()) {
            // Initialize with the first car in the list
            Car lowestCostCar = carData.getFirst();

            // Iterate through the car list to find the car with the lowest price
            for (Car car : carData) {
                if (car.price < lowestCostCar.price) {
                    lowestCostCar = car;
                }
            }

            // Output the model and price of the lowest cost car
            System.out.println("Model: " + lowestCostCar.model);
            System.out.println("Price: $" + lowestCostCar.price);
        } else {
            // If no valid car data is available, output an appropriate message
            System.out.println("No valid car data available.");
        }
    }

    public static void main(String[] args) throws IOException {
        batchRead();
    }
}
