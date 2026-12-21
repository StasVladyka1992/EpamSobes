package shop.app;

import shop.api.PaymentService;
import shop.model.Order; // доступен без requires shop.model — благодаря requires transitive в shop.api

import java.util.ServiceLoader;

public class Main {
    public static void main(String[] args) throws Exception {
        Order order = new Order(1, "Книга", 25.5);

        // 1. ServiceLoader находит все реализации, объявленные через provides ... with
        for (PaymentService service : ServiceLoader.load(PaymentService.class)) {
            System.out.println(service.name() + " -> " + service.pay(order));
        }

        // 2. Сильная инкапсуляция: класс CardPayment public, но его пакет не экспортирован.
        //    import shop.payment.CardPayment;        // не скомпилируется
        //    import shop.api.internal.Validator;     // не скомпилируется: экспорт только для shop.payment
        //    Через рефлексию тоже нельзя:
        try {
            Class<?> cls = Class.forName("shop.payment.CardPayment");
            cls.getDeclaredConstructor().newInstance();
        } catch (IllegalAccessException e) {
            System.out.println("Рефлексия запрещена: " + e.getMessage());
        }

        // 3. Информация о модулях в рантайме
        Module module = Main.class.getModule();
        System.out.println("Модуль: " + module.getName());
        System.out.println("Дескриптор: " + module.getDescriptor());
    }
}
