package org.example.entity.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Participant {
    @JsonProperty("participantName")
    private String name;

    @JsonProperty("participantProject")
    private String project;
}
