package org.parking.lot.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class Ticket {

    private final String id = UUID.randomUUID().toString();
    private Vehicle vehicle;
    private LocalDateTime entryTime;
    private String parkingSpotId;
}
