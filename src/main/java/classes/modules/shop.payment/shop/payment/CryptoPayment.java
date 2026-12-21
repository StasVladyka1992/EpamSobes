package shop.payment;

import shop.api.PaymentService;
import shop.api.internal.Validator;
import shop.model.Order;

public class CryptoPayment implements PaymentService {
    @Override
    public String name() {
        return "crypto";
    }

    @Override
    public String pay(Order order) {
        Validator.validate(order);
        return "Заказ #" + order.id() + " оплачен криптой: " + order.amount();
    }
}
