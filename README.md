# AQA UI Test Playground

Автотесты UI для http://www.uitestingplayground.com на Java + Selenium + JUnit + Allure.

## Требования

- JDK 21
- Google Chrome
- Интернет к `uitestingplayground.com`

`chromedriver` ставить не нужно: Selenium Manager скачает его сам.

## Быстрый запуск (Windows)

```bash
.\gradlew.bat clean test allureReport --rerun-tasks --continue
```
## Быстрый запуск (macOS/Linux)

```bash
./gradlew clean test allureReport --rerun-tasks --continue
```

Что это делает:
- всегда прогоняет тесты заново (`--rerun-tasks`);
- продолжает сборку даже если есть упавшие тесты (`--continue`);
- собирает Allure HTML-отчёт.

## Где смотреть отчёт

- Сырые данные: `build/allure-results/`
- HTML: `build/reports/allure-report/allureReport/`

Важно: не открывайте `index.html` через `file://` (двойной клик). Открывайте отчёт через сервер:

## Отчет (Windows)

```bash
.\gradlew.bat allureServe
```

## Отчет (macOS/Linux)

```bash
./gradlew allureServe
```

## Логи и падения

- Лог запуска: `build/logs/test.log`
- При падении теста в Allure прикладываются:
  - скриншот;
  - URL и title страницы;
  - текст ошибки и stack trace.
