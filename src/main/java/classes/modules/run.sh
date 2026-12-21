#!/usr/bin/env bash
# Компиляция и запуск примера модульной системы (JPMS).
# Пример не собирается Maven'ом (исключён в pom.xml), т.к. основной проект работает на classpath.
set -euo pipefail
cd "$(dirname "$0")"
OUT="${TMPDIR:-/tmp}/jpms-example-out"
rm -rf "$OUT"

# --module-source-path: каждая подпапка = модуль (имя папки = имя модуля)
javac -d "$OUT" --module-source-path . $(find . -name '*.java')

# --module-path: где искать модули; -m модуль/главный.класс
java --module-path "$OUT" -m shop.app/shop.app.Main

# Полезное:
# java --module-path "$OUT" --describe-module shop.payment   # описание модуля
# java --module-path "$OUT" --show-module-resolution -m shop.app/shop.app.Main
# jdeps --module-path "$OUT" -m shop.app                     # зависимости
