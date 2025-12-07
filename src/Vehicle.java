public abstract class Vehicle {
    private String plate;
    private VehicleType type;

    public Vehicle(String plate, VehicleType type) {
        this.plate = plate;
        this.type = type;
    }

    public String getPlate() {
        return plate;
    }

    public VehicleType getType() {
        return type;
    }

    // Polymorphism göstermek için abstract method
    public abstract String getDescription();

    @Override
    public String toString() {
        return getDescription() + " - Plate: " + plate;
    }
}