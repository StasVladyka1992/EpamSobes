/**
 * API модуль: интерфейс сервиса оплаты.
 */
module shop.api {
    // transitive: Order есть в сигнатуре PaymentService, поэтому всем, кто читает shop.api,
    // автоматически становится доступен и shop.model (подтягивать его самому не нужно)
    requires transitive shop.model;

    exports shop.api;                               // доступен всем
    exports shop.api.internal to shop.payment;      // квалифицированный экспорт: только для shop.payment
}
