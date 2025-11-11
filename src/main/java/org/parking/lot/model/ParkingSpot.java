package org.parking.lot.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.parking.lot.enums.VehicleType;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

@Getter
@Setter
@RequiredArgsConstructor
public class ParkingSpot {

    private String id = UUID.randomUUID().toString();
    private AtomicBoolean isOccupied = new AtomicBoolean(false);
    private final VehicleType vehicleType;

    public boolean parkVehicle() {
        return isOccupied.compareAndSet(false, true);
    }

    public void unParkVehicle() {
        isOccupied.set(false);
    }
}
