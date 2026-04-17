package org.example.entity.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Event {
    @JsonProperty("eventName")
    private String event;

    @JsonProperty("eventDate")
    private String date;

    @JsonProperty("eventParticipants")
    private List<Participant> participants;
}
