package shop.api;

import shop.model.Order;

/** Сервисный интерфейс: реализации находятся через ServiceLoader. */
public interface PaymentService {
    String name();

    String pay(Order order);
}
