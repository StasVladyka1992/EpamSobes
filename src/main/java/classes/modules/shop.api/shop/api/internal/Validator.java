package shop.api.internal;

import shop.model.Order;

/** Вспомогательный класс: public, но виден только модулю shop.payment (exports ... to). */
public final class Validator {
    private Validator() {
    }

    public static void validate(Order order) {
        if (order.amount() <= 0) {
            throw new IllegalArgumentException("Сумма должна быть > 0: " + order);
        }
    }
}
