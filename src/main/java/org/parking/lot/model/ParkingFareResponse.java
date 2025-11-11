package org.parking.lot.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@Builder
@ToString
public class ParkingFareResponse {
    private double fare;
    private long hoursParked;
    private double baseFare;
    private double hourlyRate;
}
