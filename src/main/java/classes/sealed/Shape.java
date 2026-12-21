package classes.sealed;

/**
 * Sealed-класс: наследоваться от него могут только классы, перечисленные в permits.
 * Каждый наследник обязан быть final, sealed или non-sealed.
 */
public sealed abstract class Shape permits Circle, Rectangle, Triangle {
    public abstract double area();
}
