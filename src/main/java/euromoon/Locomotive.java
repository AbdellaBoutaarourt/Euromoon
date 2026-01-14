public abstract class Locomotive {
    private String model;
    private int maxWagons;
    private int firstClassCapacity;
    private int secondClassCapacity;

    public Locomotive(String model, int maxWagons) {
        this.model = model;
        this.maxWagons = maxWagons;
        this.firstClassCapacity = 40;
        this.secondClassCapacity = 40;
    }

    public String getModel() {
        return model;
    }

    public int getMaxWagons() {
        return maxWagons;
    }

    public int getFirstClassCapacity() {
        return firstClassCapacity;
    }

    public int getSecondClassCapacity() {
        return secondClassCapacity;
    }

    public int getTotalCapacity() {
        return firstClassCapacity + secondClassCapacity;
    }

    @Override
    public String toString() {
        return String.format("%s (Max wagons: %d, Capacity: %d)", model, maxWagons, getTotalCapacity());
    }
}