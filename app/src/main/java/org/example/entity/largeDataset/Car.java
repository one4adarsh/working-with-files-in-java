package org.example.entity.largeDataset;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Car {
    public String model;
    public double price;
    public String transmission;
    public int year;
    public int distance_traveled_km;
    public String color;
}
