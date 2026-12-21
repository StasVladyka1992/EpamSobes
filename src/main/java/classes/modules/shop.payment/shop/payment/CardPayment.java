package shop.payment;

import shop.api.PaymentService;
import shop.api.internal.Validator;
import shop.model.Order;

public class CardPayment implements PaymentService {
    @Override
    public String name() {
        return "card";
    }

    @Override
    public String pay(Order order) {
        Validator.validate(order); // доступно благодаря exports shop.api.internal to shop.payment
        return "Заказ #" + order.id() + " оплачен картой: " + order.amount();
    }
}
