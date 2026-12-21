package classes.sealed;

/**
 * Sealed-интерфейс. Реализовать его могут только Car и Truck.
 * Record неявно final, поэтому отлично подходит как наследник sealed-интерфейса.
 */
public sealed interface Vehicle permits Car, Truck {
    int wheels();
}
