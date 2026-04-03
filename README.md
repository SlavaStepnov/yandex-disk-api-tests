# Яндекс.Диск API AutoTests

## Технологии

- Java 11
- JUnit 5
- RestAssured
- Maven

## Запуск тестов

1. Открыть `src/main/resources/config.properties`
2. Вставить OAuth-токен после `token=` 
3. Если нет и лень создавать `y0__xCK4O0dGNbhPyDK_dL4FluRk8nC-FFr0-dbK0-sAtKUjY2X`
4. Выполнить: `mvn clean test`

## Тесты

| Метод  | Описание                     |
|--------|------------------------------|
| GET    | Получение информации о папке |
| PUT    | Создание папки               |
| DELETE | Удаление папки               |
| POST   | Перемещение папки            |

## Структура

- `client/` - API клиент
- `config/` - конфигурация
- `constants/` - статус коды
- `spec/` - спецификации запросов