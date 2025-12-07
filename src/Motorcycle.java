public class Motorcycle extends Vehicle {

    public Motorcycle(String plate) {
        super(plate, VehicleType.MOTORCYCLE);
    }

    @Override
    public String getDescription() {
        return "Motorcycle";
    }
}