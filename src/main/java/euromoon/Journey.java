import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Journey {
    private String departureStation;
    private String arrivalStation;
    private LocalDateTime departureTime;
    private Train train;
    private Conductor driver;
    private List<Steward> stewards;

    public Journey(String departureStation, String arrivalStation, LocalDateTime departureTime) {
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.departureTime = departureTime;
        this.stewards = new ArrayList<>();
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public void setDriver(Conductor driver) {
        this.driver = driver;
    }

    public boolean addSteward(Steward steward) {
        if (stewards.size() >= 3 && !stewards.contains(steward)) {
            return false;
        }
        if (!stewards.contains(steward)) {
            stewards.add(steward);
            return true;
        }
        return false;
    }

    public boolean isReadyForDeparture() {
        return train != null && driver != null && stewards.size() >= 3;
    }

    public String getDepartureStation() {
        return departureStation;
    }

    public String getArrivalStation() {
        return arrivalStation;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public Train getTrain() {
        return train;
    }

    public Conductor getDriver() {
        return driver;
    }

    public List<Steward> getStewards() {
        return new ArrayList<>(stewards);
    }

    public String getJourneyId() {
        return departureStation + "_" + arrivalStation + "_" +
               departureTime.toString().replace(":", "-");
    }

    @Override
    public String toString() {
        return String.format("Journey: %s -> %s at %s (Train: %s, Ready: %s)",
            departureStation, arrivalStation, departureTime,
            train != null ? train.getLocomotive().getModel() : "Not assigned",
            isReadyForDeparture());
    }
}