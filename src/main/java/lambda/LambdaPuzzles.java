package lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Вопросы с собеседований в формате "что выведет / скомпилируется ли".
 * Ответы — в комментариях "Ответ:" (сначала подумай сам).
 */
public class LambdaPuzzles {

    private final String name = "внешний объект";

    @Override
    public String toString() {
        return name;
    }

    /*
     * Пазл 1. this в лямбде и в анонимном классе.
     * Ответ: лямбда не создаёт новую область видимости — this указывает на внешний объект.
     *        В анонимном классе this — сам экземпляр анонимного класса.
     */
    void puzzle1() {
        Runnable lambda = () -> System.out.println("П1 лямбда: " + this);
        Runnable anon = new Runnable() {
            @Override
            public void run() {
                System.out.println("П1 анонимный: " + this.getClass().getSimpleName().isEmpty()
                        + " (this — анонимный класс, без имени)");
            }
        };
        lambda.run();
        anon.run();
    }

    /*
     * Пазл 2. Захват переменных в цикле.
     * Что выведет? Скомпилируется ли вариант с обычным for (int i ...)?
     * Ответ: с for-each по коллекции — да (переменная новая на каждой итерации и effectively final),
     *        с for (int i = 0; ...; i++) и захватом i — нет: i меняется.
     */
    static void puzzle2() {
        List<Supplier<Integer>> suppliers = new ArrayList<>();
        for (int x : List.of(1, 2, 3)) {
            suppliers.add(() -> x * 10);
        }
        // for (int i = 0; i < 3; i++) suppliers.add(() -> i); // не скомпилируется
        System.out.print("П2: ");
        suppliers.forEach(s -> System.out.print(s.get() + " ")); // 10 20 30
        System.out.println();
    }

    /*
     * Пазл 3. Захватывается значение или ссылка?
     * Ответ: захватывается значение переменной (для объекта — ссылка на него).
     *        Саму переменную менять нельзя, а состояние объекта — можно.
     */
    static void puzzle3() {
        List<String> list = new ArrayList<>();
        Runnable r = () -> list.add("добавлено из лямбды");
        r.run();
        // list = new ArrayList<>(); // если раскомментировать — лямбда выше перестанет компилироваться
        System.out.println("П3: " + list);
    }

    /*
     * Пазл 4. Порядок в compose / andThen.
     * Ответ: f.andThen(g) = g(f(x)) → (2+1)*10 = 30; f.compose(g) = f(g(x)) → 2*10+1 = 21.
     */
    static void puzzle4() {
        Function<Integer, Integer> plus1 = x -> x + 1;
        Function<Integer, Integer> times10 = x -> x * 10;
        System.out.println("П4: " + plus1.andThen(times10).apply(2) + " " + plus1.compose(times10).apply(2));
    }

    /*
     * Пазл 5. Можно ли присвоить лямбду переменной типа Object?
     * Ответ: нет — у лямбды нет собственного типа, нужен целевой функциональный интерфейс.
     *        Object o = () -> {};            // ошибка компиляции
     *        Object o = (Runnable) () -> {}; // ок
     */
    static void puzzle5() {
        Object o = (Runnable) () -> System.out.println("П5: каст к Runnable задаёт целевой тип");
        ((Runnable) o).run();
    }

    /*
     * Пазл 6. Checked-исключения.
     * Ответ: Function.apply не объявляет throws, поэтому внутри лямбды checked-исключение
     *        нужно обработать (или написать свой интерфейс с throws).
     */
    @FunctionalInterface
    interface ThrowingFunction<T, R> {
        R apply(T t) throws Exception;
    }

    static <T, R> Function<T, R> unchecked(ThrowingFunction<T, R> f) {
        return t -> {
            try {
                return f.apply(t);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }

    static void puzzle6() {
        // Function<String, Class<?>> f = Class::forName; // ошибка: unhandled ClassNotFoundException
        Function<String, Class<?>> f = unchecked(Class::forName);
        System.out.println("П6: " + f.apply("java.lang.String").getSimpleName());
    }

    public static void main(String[] args) {
        new LambdaPuzzles().puzzle1();
        puzzle2();
        puzzle3();
        puzzle4();
        puzzle5();
        puzzle6();
    }
}
