package classes.sealed;

public record Car(String model) implements Vehicle {
    @Override
    public int wheels() {
        return 4;
    }
}
