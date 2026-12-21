/**
 * Модуль-приложение. Ничего не знает о shop.payment во время компиляции:
 * реализации подставляются в рантайме через ServiceLoader.
 */
module shop.app {
    requires shop.api;              // + shop.model транзитивно

    uses shop.api.PaymentService;   // объявляем, что потребляем этот сервис

    // opens shop.app to some.framework;  // открыть пакет для глубокой рефлексии (напр. Jackson/Spring)
}
