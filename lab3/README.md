# Лабораторная работа №3

Сервер с множественными `UDP`-соединениями для группы клиентов

## Требования для сборки

- Apache Maven 3+
- JDK 21+

## Сборка

Проект состоит из 3 модулей - `client` (клиент), `server` (сервер) и `commons` (общий модуль). Собрать все модули:
```shell
mvn clean package
```

## Запуск

### Сервер

```shell
java -jar server/target/server.jar
```

### Клиент

```shell
java -jar client/target/client.jar
```
