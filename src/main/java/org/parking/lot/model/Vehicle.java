package org.parking.lot.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.parking.lot.enums.VehicleType;

@Getter
@Setter
@AllArgsConstructor
public abstract class Vehicle {

    protected VehicleType type;
    protected String number;
}
