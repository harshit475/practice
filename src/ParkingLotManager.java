import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



/*
Vehicle enters - entry gate - ticket generates - assign slot - car parked at parking slot - exit gate - Fees Receipt Generated  - payment - exit

FR :
- User should be able to enter Parking lot
- Multiple Entry Gate should assign Parking slot, generate ticket
- Multiple Exit Fate should generate fee receipt
- USer pay the amount to go

NFR :
- Multiple vehicle should not be assign same slot
- low latency

Entities :
- Vehicle   - has vehicle type
- Vehicle Type - enum - BIKE,CAR, Truck
- Ticket
- Entry Gate
- Exit Gate
- Parking Slot
- Parking Floor
- ParkingLot
- FeesReceipt
- Payment
- ParkingLotManager

 */

public class ParkingLotManager {
    public static void main(String[] args) {

        ParkingSlot slot1 = new ParkingSlot(1);
        ParkingSlot slot2 = new ParkingSlot(2);
        ParkingSlot slot3 = new ParkingSlot(3);
        ParkingSlot slot4 = new ParkingSlot(4);
        ParkingSlot slot5 = new ParkingSlot(5);
        List<ParkingSlot> bikeParkingSlots = List.of(slot1,slot2);
        List<ParkingSlot> carParkingSlots = List.of(slot3,slot4);
        List<ParkingSlot> truckParkingSlots = List.of(slot5);

        ParkingFloor parkingFloor = new ParkingFloor();
        parkingFloor.parkingSlotMap.get(VehicleType.BIKE).addAll(bikeParkingSlots);
        parkingFloor.parkingSlotMap.get(VehicleType.CAR).addAll(carParkingSlots);
        parkingFloor.parkingSlotMap.get(VehicleType.TRUCK).addAll(truckParkingSlots);

        ParkingLot parkingLot = new ParkingLot(List.of(parkingFloor), new EntryGate(), new ExitGate());
        Vehicle car = new Car(VehicleType.CAR);
        Ticket carTicket = parkingLot.generateTicket(car);
        ParkingSlot carSlot = parkingLot.getParkingSlot(car);

        System.out.println("Parking Status - "+car.isParked);

        carSlot.isFree = true;
        System.out.println("Parking Status - " + car.isParked);

    }

}

class ParkingLot{

    List<ParkingFloor>  parkingFloors;
    EntryGate entryGate;
    ExitGate exitFate;
    public ParkingLot(List<ParkingFloor> parkingFloors, EntryGate entryGate, ExitGate exitFate) {
        this.parkingFloors = parkingFloors;
        this.entryGate = entryGate;
        this.exitFate = exitFate;
    }

    public Ticket generateTicket(Vehicle vehicle){
        System.out.println("GENERATING TICKET");
        return new Ticket(vehicle);
    }

    ParkingSlot getParkingSlot(Vehicle vehicle){
        for(ParkingFloor floor : parkingFloors){
            ParkingSlot slot = floor.getEmptyParkingSlot(vehicle.type);
            if(null!=slot){
                System.out.println("Assigning Slot");
                vehicle.isParked = true;
                return slot;
            }
        }
        System.out.println("Parking Lot is Full");
        return null;
    }

}
class EntryGate {
    Ticket generateTicket(Vehicle vehicle){
        return new Ticket(vehicle);
    }
}

class ExitGate {
    Receipt generateReceipt(Ticket ticket){
        return new Receipt(ticket);
    }
}

class Receipt{
    int amount;
    LocalDateTime exitTime;
    Ticket ticket;

    public Receipt(Ticket ticket) {
        this.amount = 0;
        this.exitTime = LocalDateTime.now();
        this.ticket = ticket;
    }

    private int getFeeAmount() {
        int hours = this.exitTime.compareTo(this.ticket.entryTime);
        return hours*(this.ticket.vehicle.getBasePrice());
    }
}
class Ticket{
    LocalDateTime entryTime;
    Vehicle vehicle;

    public Ticket(Vehicle vehicle) {
        this.vehicle = vehicle;
        entryTime = LocalDateTime.now();
    }
}
class ParkingFloor{

    Map<VehicleType,List<ParkingSlot>> parkingSlotMap;

    public ParkingFloor() {
        parkingSlotMap = new HashMap<>();
        parkingSlotMap.put(VehicleType.BIKE, new ArrayList<>());
        parkingSlotMap.put(VehicleType.CAR, new ArrayList<>());
        parkingSlotMap.put(VehicleType.TRUCK, new ArrayList<>());
    }

    ParkingSlot getEmptyParkingSlot(VehicleType type){
        List<ParkingSlot> allParkingSlots = parkingSlotMap.get(type);
        for(ParkingSlot slot : allParkingSlots){
            if(slot.isFree) return slot;
        }
        System.out.println("No Free Slot Available");
        return null;
    }

    void freeParkingSlot(VehicleType type, ParkingSlot filledSlot){
        List<ParkingSlot> allParkingSlots = parkingSlotMap.get(type);
        for(ParkingSlot slot : allParkingSlots){
            if(slot.slotId==filledSlot.slotId) filledSlot.isFree = true;
            return;
        }
        System.out.println("Invalid Slot Id entered");
    }

}

class ParkingSlot{
    int slotId;
    boolean isFree;
    Vehicle vehicle;

    public ParkingSlot(int slotId) {
        this.slotId = slotId;
        this.isFree = false;
    }
}

//interface Vehicle{
//    int getBasePrice();
////    VehicleType getVehicleType();
//}

abstract class Vehicle{

    VehicleType type;
    boolean isParked;
    public Vehicle(VehicleType type) {
        this.type=type;
        isParked = false;
    }

    abstract int getBasePrice();

}

class Car extends Vehicle{

    Car(VehicleType type){
        super(type);
    }

    @Override
    public int getBasePrice() {
        return 200;
    }
}
class Bike extends Vehicle{

    Bike(VehicleType type){
        super(type);
    }

    @Override
    public int getBasePrice() {
        return 100;
    }
}
class Truck extends Vehicle{

    Truck(VehicleType type){
        super(type);
    }

    @Override
    public int getBasePrice() {
        return 500;
    }
}

enum VehicleType{
    BIKE,CAR,TRUCK;
}
