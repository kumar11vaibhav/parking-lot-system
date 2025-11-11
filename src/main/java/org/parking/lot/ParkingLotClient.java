package org.parking.lot;

import org.parking.lot.enums.VehicleType;
import org.parking.lot.model.ParkingFareResponse;
import org.parking.lot.model.Ticket;
import org.parking.lot.service.EntryGateService;
import org.parking.lot.service.ExitGateService;

import java.time.LocalDateTime;

public class ParkingLotClient {
    public static void main(String[] args) throws InterruptedException {
        ParkingLotAdmin parkingLotAdmin = new ParkingLotAdmin();
        ExitGateService exitGateService = new ExitGateService();
        EntryGateService entryGateService = new EntryGateService();
        String parkingLotId = ParkingLotAdmin.parkingLots
                .entrySet().stream().filter(parkingLotMap ->
                    !parkingLotMap.getValue().getParkingFloorMap().isEmpty()
                ).findFirst().get().getKey();

        System.out.println("############# Initial state ##########");
        ParkingLotAdmin.printParkingStructure(parkingLotId);


        Ticket ticket1 = entryVehicle(entryGateService, parkingLotId, "KK-12-DF-8745",
                VehicleType.CAR, LocalDateTime.now().minusHours(8));

        Thread.sleep(2000);
        Ticket ticket2 = entryVehicle(entryGateService, parkingLotId,
                "JH-12-FG-6733", VehicleType.CAR,
                LocalDateTime.now().minusHours(4));

//        Ticket ticket3 = entryVehicle(entryGateService, parkingLotId,
//                "JH-55-HJ-7953", VehicleType.BIKE,
//                LocalDateTime.now().minusHours(2));

        Thread t1 = new Thread(() -> entryVehicle(entryGateService, parkingLotId,
                "MH-85-HJ-4533", VehicleType.BIKE,
                LocalDateTime.now().minusHours(2)));

        Thread t2 = new Thread(() -> entryVehicle(entryGateService, parkingLotId,
                "JH-66-GJ-2455", VehicleType.BIKE,
                LocalDateTime.now().minusHours(5)));

        Thread t3 = new Thread(() -> entryVehicle(entryGateService, parkingLotId,
                "JH-66-GJ-2455", VehicleType.BIKE,
                LocalDateTime.now().minusHours(5)));

        Thread t4 = new Thread(() -> entryVehicle(entryGateService, parkingLotId,
                "JH-66-GJ-2455", VehicleType.BIKE,
                LocalDateTime.now().minusHours(5)));

        long start = System.currentTimeMillis();
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        long end = System.currentTimeMillis();
        System.out.println("Duration: " + (end - start));

//        Ticket ticket4 = entryVehicle(entryGateService, parkingLotId,
//                "JH-55-HJ-7953", VehicleType.BIKE,
//                LocalDateTime.now().minusHours(2));
//
//        Ticket ticket5 = entryVehicle(entryGateService, parkingLotId,
//                "JH-66-GJ-2455", VehicleType.BIKE,
//                LocalDateTime.now().minusHours(5));

        exitVehicle(exitGateService, parkingLotId, ticket2, "UPI");

//        exitVehicle(exitGateService, parkingLotId, ticket3, "DEBIT_CARD");
    }

    private static void exitVehicle(ExitGateService exitGateService, String parkingLotId,
                                    Ticket ticket, String paymentMethod) {
        ParkingFareResponse fareForTicket = exitGateService.performExit(parkingLotId, ticket);
        System.out.println(fareForTicket);
        exitGateService.payFare(ticket, fareForTicket.getFare(), paymentMethod);
        System.out.printf("############# After %s (%s) Exit ##########%n",
                ticket.getVehicle().getType(), ticket.getVehicle().getNumber());
        ParkingLotAdmin.printParkingStructure(parkingLotId);

    }

    private static Ticket entryVehicle(EntryGateService entryGateService, String parkingLotId,
                                     String vehicleNumber, VehicleType vehicleType,
                                     LocalDateTime entryTime) {
        Ticket ticket = entryGateService.performEntry(vehicleType,
                parkingLotId, entryTime, vehicleNumber);
        System.out.printf("############# After %s (%s) Entry ##########%n", vehicleType,
                vehicleNumber);
        ParkingLotAdmin.printParkingStructure(parkingLotId);

        return ticket;
    }
}