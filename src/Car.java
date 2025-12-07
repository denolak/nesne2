public class Car extends Vehicle {

    public Car(String plate) {
        super(plate, VehicleType.CAR);
    }

    @Override
    public String getDescription() {
        return "Car";
    }
}