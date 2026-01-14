import java.util.ArrayList;
import java.util.List;

public class Train {
    private Locomotive locomotive;
    private List<Wagon> wagons;

    public Train(Locomotive locomotive) {
        this.locomotive = locomotive;
        this.wagons = new ArrayList<>();
    }

    public boolean addWagon(Wagon wagon) {
        if (wagons.size() >= locomotive.getMaxWagons()) {
            return false;
        }
        wagons.add(wagon);
        return true;
    }

    public Locomotive getLocomotive() {
        return locomotive;
    }

    public List<Wagon> getWagons() {
        return new ArrayList<>(wagons);
    }

    public int getTotalFirstClassCapacity() {
        int total = locomotive.getFirstClassCapacity();
        for (Wagon wagon : wagons) {
            total += wagon.getFirstClassSeats();
        }
        return total;
    }

    public int getTotalSecondClassCapacity() {
        int total = locomotive.getSecondClassCapacity();
        for (Wagon wagon : wagons) {
            total += wagon.getSecondClassSeats();
        }
        return total;
    }

    public int getTotalCapacity() {
        return getTotalFirstClassCapacity() + getTotalSecondClassCapacity();
    }

    @Override
    public String toString() {
        return String.format("Train with %s and %d wagons (Total capacity: %d)",
            locomotive.getModel(), wagons.size(), getTotalCapacity());
    }
}