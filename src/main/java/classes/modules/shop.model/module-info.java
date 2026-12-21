/**
 * Самый базовый модуль: только модели данных.
 * Неявно читает java.base (requires java.base не пишется).
 */
module shop.model {
    exports shop.model;   // пакет доступен всем модулям, которые сделают requires shop.model
}
