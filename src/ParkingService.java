
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

public class ParkingService implements Payable {

    private int capacity;
    private Repository<ParkingTicket> ticketRepository = new Repository<>();
    private Map<String, ParkingTicket> activeTickets = new HashMap<>(); // plate -> ticket
    private Set<String> knownPlates = new HashSet<>(); // sadece Set örneği

    public ParkingService(int capacity) {
        this.capacity = capacity;
    }

    public boolean isFull() {
        return activeTickets.size() >= capacity;
    }

    public ParkingTicket enterParking(String plate, VehicleType type) {
        if (isFull()) {
            throw new IllegalStateException("Parking is full!");
        }
        if (activeTickets.containsKey(plate)) {
            throw new IllegalStateException("This vehicle is already inside!");
        }

        Vehicle vehicle;
        switch (type) {
            case CAR:
                vehicle = new Car(plate);
                break;
            case MOTORCYCLE:
                vehicle = new Motorcycle(plate);
                break;
            default:
                throw new IllegalArgumentException("Unknown vehicle type");
        }

        String ticketId = UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        ParkingTicket ticket = new ParkingTicket(ticketId, vehicle, LocalDateTime.now());

        activeTickets.put(plate, ticket);
        ticketRepository.add(ticket);
        knownPlates.add(plate);

        return ticket;
    }

    public ParkingTicket exitParking(String plate) {
        ParkingTicket ticket = activeTickets.get(plate);
        if (ticket == null) {
            throw new IllegalStateException("Vehicle not found in parking!");
        }

        LocalDateTime exitTime = LocalDateTime.now();
        ticket.setExitTime(exitTime);
        long minutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
        if (minutes <= 0) {
            minutes = 1;
        }

        double fee = calculateFee(minutes);
        ticket.setTotalFee(fee);

        activeTickets.remove(plate);
        return ticket;
    }

    public List<ParkingTicket> getActiveTickets() {
        // Lambda ile liste üretelim
        List<ParkingTicket> list = new ArrayList<>();
        activeTickets.values().forEach(list::add);
        return list;
    }

    public List<ParkingTicket> getAllTickets() {
        return ticketRepository.getAll();
    }

    @Override
    public double calculateFee(long minutes) {
        // Çok basit bir fiyatlandırma:
        // İlk 60 dk = 50, sonrasında her 30 dk için 20
        if (minutes <= 60) {
            return 50.0;
        }
        long extraMinutes = minutes - 60;
        long halfHours = (extraMinutes + 29) / 30; // yukarı yuvarla
        return 50.0 + halfHours * 20.0;
    }
}