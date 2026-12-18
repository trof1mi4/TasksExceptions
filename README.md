# Практикум по исключениям · Java 21

Открой папку в IntelliJ IDEA, выбери JDK 21 и запусти [Main](src/Main.java). Если папка src не распознана автоматически, отметь её как Sources Root. Зависимостей нет. Все 44 проверки запускаются за один раз. Код выхода 1 означает, что остались ошибки.

На старте методы бросают UnsupportedOperationException. Замени заглушки TODO своим кодом. В задаче 03 измени также сигнатуру, в 10 заполни два класса. Служебные типы вложены в классы задач. Можно добавлять свои классы в пакет задания. Оставь Main, Checks и Tests без изменений. После каждого решения запусти Main ещё раз.

Перед написанием кода ответь на три вопроса. Где впервые известно о проблеме? Кто может принять решение о восстановлении? Что нужно сохранить для диагностики? На разборе объясни выбор между checked и unchecked, а также каждый catch и finally.

## Запуск из PowerShell в корне проекта

~~~powershell
$sources = (Get-ChildItem src -Recurse -Filter *.java).FullName
javac -encoding UTF-8 -d out @sources
if ($LASTEXITCODE -eq 0) { java -cp out Main }
~~~

## Задания

- [01 · Размер страницы каталога](src/tasks/t01page/README.md)
- [02 · Резерв на складе](src/tasks/t02stock/README.md)
- [03 · Недоступный курс валют](src/tasks/t03rates/README.md)
- [04 · Импорт отправлений](src/tasks/t04importer/README.md)
- [05 · Необязательный баннер](src/tasks/t05config/README.md)
- [06 · Закрытие отчёта](src/tasks/t06report/README.md)
- [07 · Блокировка фоновой задачи](src/tasks/t07job/README.md)
- [08 · Повторная доставка уведомления](src/tasks/t08delivery/README.md)
- [09 · Остановка обработчика очереди](src/tasks/t09worker/README.md)
- [10 · Выдача заказа по слоям](src/tasks/t10orders/README.md)
