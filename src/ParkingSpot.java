public class ParkingSpot {
    private int number;
    private Vehicle currentVehicle;

    public ParkingSpot(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    public void setCurrentVehicle(Vehicle currentVehicle) {
        this.currentVehicle = currentVehicle;
    }

    public boolean isEmpty() {
        return currentVehicle == null;
    }
}