package classes.sealed;

public class SealedDemo {

    // Компилятор знает все подтипы Shape, поэтому switch исчерпывающий — default не нужен.
    static String describe(Shape shape) {
        return switch (shape) {
            case Circle c -> "Круг радиусом " + c.radius();
            case Square s -> "Квадрат со стороной " + s.width(); // более узкий тип — раньше Rectangle
            case Rectangle r -> "Прямоугольник " + r.width() + "x" + r.height();
            case Triangle t -> "Треугольник";
        };
    }

    static String describe(Vehicle vehicle) {
        return switch (vehicle) {
            case Car(String model) -> "Машина " + model;          // record pattern
            case Truck t -> "Грузовик на " + t.loadCapacityTons() + " т";
        };
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(1), new Rectangle(2, 3), new Square(4), new Triangle(3, 4)};
        for (Shape s : shapes) {
            System.out.printf("%s, площадь = %.2f%n", describe(s), s.area());
        }

        Vehicle[] vehicles = {new Car("Tesla"), new Truck(20)};
        for (Vehicle v : vehicles) {
            System.out.println(describe(v) + ", колёс: " + v.wheels());
        }

        // class Hexagon extends Shape {}      // ошибка компиляции: Hexagon нет в permits
        // class Bike implements Vehicle {}    // ошибка компиляции: Bike нет в permits
    }
}
