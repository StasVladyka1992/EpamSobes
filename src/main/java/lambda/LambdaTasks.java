package lambda;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Задачки на лямбды и функциональные интерфейсы.
 * Формат: условие в комментарии, решение — в методе taskN().
 * Попробуй сначала решить сам, потом сверься с решением.
 */
public class LambdaTasks {

    record Employee(String name, String department, int salary, int age) {
    }

    static final List<Employee> EMPLOYEES = List.of(
            new Employee("Анна", "IT", 3000, 28),
            new Employee("Борис", "IT", 4500, 35),
            new Employee("Вера", "HR", 2000, 41),
            new Employee("Глеб", "Sales", 2500, 23),
            new Employee("Дина", "HR", 2200, 30),
            new Employee("Егор", "Sales", 3900, 45)
    );

    /*
     * Задача 1. Predicate.
     * Напиши Predicate<String>, который проверяет, что строка не null, не пустая
     * и начинается с заглавной буквы. Собери его из трёх маленьких предикатов через and().
     */
    static void task1() {
        Predicate<String> notNull = Objects::nonNull;
        Predicate<String> notEmpty = s -> !s.isEmpty();
        Predicate<String> startsUpper = s -> Character.isUpperCase(s.charAt(0));
        Predicate<String> valid = notNull.and(notEmpty).and(startsUpper); // and — короткое замыкание

        List<String> input = Arrays.asList("Java", "", null, "kotlin", "Scala");
        System.out.println("1) " + input.stream().filter(valid).toList()); // [Java, Scala]
    }

    /*
     * Задача 2. Function и композиция.
     * Есть Function<String,String> trim и Function<String,String> toUpper.
     * Получи функцию "trim, потом upper" двумя способами: andThen и compose.
     * Затем добавь функцию длины строки (Function<String,Integer>).
     */
    static void task2() {
        Function<String, String> trim = String::trim;
        Function<String, String> upper = String::toUpperCase;

        Function<String, String> a = trim.andThen(upper);   // сначала trim, потом upper
        Function<String, String> b = upper.compose(trim);   // то же самое: compose выполняет аргумент первым
        Function<String, Integer> length = a.andThen(String::length);

        System.out.println("2) " + a.apply("  hello ") + " | " + b.apply(" hi ") + " | " + length.apply("  abc  "));
    }

    /*
     * Задача 3. Supplier и ленивые вычисления.
     * Напиши метод getOrDefault(String value, Supplier<String> fallback),
     * который вызывает fallback ТОЛЬКО если value == null. Докажи, что вызов ленивый.
     */
    static String getOrDefault(String value, Supplier<String> fallback) {
        return value != null ? value : fallback.get();
    }

    static void task3() {
        Supplier<String> expensive = () -> {
            System.out.println("   ...дорогое вычисление");
            return "default";
        };
        System.out.println("3) " + getOrDefault("есть", expensive)); // expensive не вызван
        System.out.println("3) " + getOrDefault(null, expensive));   // вызван
        // Аналог в JDK: Optional.orElseGet(supplier) vs orElse(value)
    }

    /*
     * Задача 4. Consumer / BiConsumer.
     * Выведи каждого сотрудника в формате "Имя (отдел)", а затем
     * через BiConsumer пройди по Map<отдел, количество>.
     */
    static void task4() {
        Consumer<Employee> print = e -> System.out.print(e.name() + " (" + e.department() + ") ");
        Consumer<Employee> separator = e -> System.out.print("; ");
        System.out.print("4) ");
        EMPLOYEES.forEach(print.andThen(separator));
        System.out.println();

        Map<String, Long> counts = EMPLOYEES.stream()
                .collect(Collectors.groupingBy(Employee::department, TreeMap::new, Collectors.counting()));
        BiConsumer<String, Long> printEntry = (dep, cnt) -> System.out.print(dep + "=" + cnt + " ");
        System.out.print("4) ");
        counts.forEach(printEntry);
        System.out.println();
    }

    /*
     * Задача 5. Comparator через лямбды.
     * Отсортируй сотрудников: по отделу по алфавиту, внутри отдела — по зарплате по убыванию.
     */
    static void task5() {
        List<Employee> sorted = new ArrayList<>(EMPLOYEES);
        sorted.sort(Comparator.comparing(Employee::department)
                .thenComparing(Employee::salary, Comparator.reverseOrder()));
        System.out.println("5) " + sorted.stream().map(Employee::name).toList());
    }

    /*
     * Задача 6. Собственный функциональный интерфейс.
     * Создай интерфейс TriFunction<A,B,C,R> и с его помощью посчитай объём параллелепипеда.
     * Почему стоит ставить @FunctionalInterface?
     */
    @FunctionalInterface // компилятор проверит, что абстрактный метод ровно один
    interface TriFunction<A, B, C, R> {
        R apply(A a, B b, C c);

        default <V> TriFunction<A, B, C, V> andThen(Function<? super R, ? extends V> after) {
            return (a, b, c) -> after.apply(apply(a, b, c)); // default-методы не мешают
        }
    }

    static void task6() {
        TriFunction<Integer, Integer, Integer, Integer> volume = (a, b, c) -> a * b * c;
        System.out.println("6) " + volume.andThen(v -> "V=" + v).apply(2, 3, 4));
    }

    /*
     * Задача 7. Ссылки на методы — 4 вида.
     * Замени каждую лямбду ссылкой на метод.
     */
    static void task7() {
        Function<String, Integer> staticRef = s -> Integer.parseInt(s);        // -> Integer::parseInt
        Function<String, Integer> staticRef2 = Integer::parseInt;              // 1) статический метод

        String prefix = "Hello, ";
        Function<String, String> boundRef = prefix::concat;                    // 2) метод конкретного объекта

        BiFunction<String, String, Boolean> unboundRef = String::equalsIgnoreCase; // 3) метод произвольного объекта (первый параметр = this)

        Supplier<List<String>> ctorRef = ArrayList::new;                       // 4) конструктор
        Function<Integer, int[]> arrayCtor = int[]::new;                       //    и конструктор массива

        System.out.println("7) " + staticRef.apply("1") + staticRef2.apply("2") + " " + boundRef.apply("World")
                + " " + unboundRef.apply("JAVA", "java") + " " + ctorRef.get() + " " + arrayCtor.apply(3).length);
    }

    /*
     * Задача 8. UnaryOperator / BinaryOperator.
     * Дан список чисел. Возведи каждое в квадрат (replaceAll + UnaryOperator),
     * затем найди максимум через BinaryOperator.maxBy.
     */
    static void task8() {
        List<Integer> nums = new ArrayList<>(List.of(3, -7, 2, 5));
        UnaryOperator<Integer> square = x -> x * x;
        nums.replaceAll(square);

        BinaryOperator<Integer> max = BinaryOperator.maxBy(Comparator.naturalOrder());
        System.out.println("8) " + nums + " max=" + nums.stream().reduce(max).orElseThrow());
    }

    /*
     * Задача 9. Примитивные специализации.
     * Посчитай сумму зарплат IT-отдела без автоупаковки.
     * Какой интерфейс используется в mapToInt? (ToIntFunction)
     */
    static void task9() {
        ToIntFunction<Employee> salary = Employee::salary;
        IntPredicate big = s -> s > 2500;
        int sum = EMPLOYEES.stream()
                .filter(e -> e.department().equals("IT"))
                .mapToInt(salary)
                .filter(big)
                .sum();
        System.out.println("9) " + sum);
    }

    /*
     * Задача 10. Функция, возвращающая функцию (каррирование).
     * Напиши Function<Integer, Function<Integer, Integer>> adder и получи из неё add5.
     */
    static void task10() {
        Function<Integer, Function<Integer, Integer>> adder = a -> b -> a + b;
        Function<Integer, Integer> add5 = adder.apply(5);
        System.out.println("10) " + add5.apply(10) + " " + adder.apply(1).apply(2));
    }

    /*
     * Задача 11. Map вместо switch (паттерн "стратегия").
     * Сделай калькулятор: Map<String, IntBinaryOperator> операций "+", "-", "*", "/".
     */
    static void task11() {
        Map<String, IntBinaryOperator> ops = Map.of(
                "+", (a, b) -> a + b,
                "-", (a, b) -> a - b,
                "*", (a, b) -> a * b,
                "/", (a, b) -> a / b
        );
        System.out.println("11) 8*3=" + ops.get("*").applyAsInt(8, 3) + ", 8/3=" + ops.get("/").applyAsInt(8, 3));
    }

    /*
     * Задача 12. Счётчик внутри лямбды.
     * Нужно посчитать, сколько раз вызвалась лямбда. Код "int count = 0; list.forEach(x -> count++);"
     * не компилируется. Почему и как исправить?
     * Ответ: локальные переменные, захваченные лямбдой, должны быть effectively final.
     * Варианты: AtomicInteger, массив из одного элемента, поле класса — или вообще stream().count().
     */
    static void task12() {
        // int count = 0;
        // EMPLOYEES.forEach(e -> count++); // ошибка: Variable used in lambda should be final or effectively final
        AtomicInteger counter = new AtomicInteger();
        EMPLOYEES.forEach(e -> counter.incrementAndGet());
        System.out.println("12) " + counter.get());
    }

    /*
     * Задача 13. Мемоизация.
     * Напиши метод memoize(Function<T,R>), который возвращает функцию,
     * кэширующую результаты. Проверь на "медленной" функции.
     */
    static <T, R> Function<T, R> memoize(Function<T, R> fn) {
        Map<T, R> cache = new HashMap<>();
        return key -> cache.computeIfAbsent(key, fn);
    }

    static void task13() {
        Function<Integer, Integer> slowSquare = x -> {
            System.out.println("   считаю " + x);
            return x * x;
        };
        Function<Integer, Integer> fast = memoize(slowSquare);
        System.out.println("13) " + fast.apply(4) + " " + fast.apply(4) + " " + fast.apply(5)); // "считаю 4" — один раз
    }

    /*
     * Задача 14 (Stream + лямбды). По списку сотрудников получи:
     *  а) Map<отдел, средняя зарплата>;
     *  б) имя самого старшего сотрудника в каждом отделе;
     *  в) строку с именами сотрудников старше 30 через запятую.
     */
    static void task14() {
        Map<String, Double> avg = EMPLOYEES.stream()
                .collect(Collectors.groupingBy(Employee::department, TreeMap::new,
                        Collectors.averagingInt(Employee::salary)));

        Map<String, String> oldest = EMPLOYEES.stream()
                .collect(Collectors.groupingBy(Employee::department, TreeMap::new,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingInt(Employee::age)),
                                opt -> opt.map(Employee::name).orElse("-"))));

        String over30 = EMPLOYEES.stream()
                .filter(e -> e.age() > 30)
                .map(Employee::name)
                .collect(Collectors.joining(", "));

        System.out.println("14) " + avg + " | " + oldest + " | " + over30);
    }

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
        task11();
        task12();
        task13();
        task14();
    }
}
