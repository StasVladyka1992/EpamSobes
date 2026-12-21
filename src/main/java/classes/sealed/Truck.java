package classes.sealed;

public final class Truck implements Vehicle {
    private final int loadCapacityTons;

    public Truck(int loadCapacityTons) {
        this.loadCapacityTons = loadCapacityTons;
    }

    public int loadCapacityTons() {
        return loadCapacityTons;
    }

    @Override
    public int wheels() {
        return 6;
    }
}
