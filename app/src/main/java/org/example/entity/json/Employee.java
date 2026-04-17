package org.example.entity.json;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private String name;
    private String position;
    private int experience;
}
