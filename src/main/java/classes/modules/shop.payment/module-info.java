/**
 * Модуль-провайдер. Свой пакет shop.payment он НЕ экспортирует:
 * реализации снаружи не видны, доступ к ним только через интерфейс PaymentService.
 */
module shop.payment {
    requires shop.api;   // shop.model читается транзитивно

    provides shop.api.PaymentService
            with shop.payment.CardPayment, shop.payment.CryptoPayment;
}
