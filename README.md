# Football Players Manager

## Изготвил:

Име: Благовест Иванов
Фак. номер: 24180040

## Описание на проекта

Система за управление на футболисти, разработена на Java
с графичен потребителски интерфейс и релационна база данни.

## Функционалности

- Визуализиране на всички футболисти.
- Добавяне на нов футболист.
- Редактиране на съществуващ футболист.
- Изтриване на футболист.
- Търсене на футболисти.
- Обновяване на таблицата.
- Изчистване на полетата за въвеждане.
- Меню за управление на програмата.
- Диалогов прозорец „За програмата“.

## Използвани технологии

- Java 17
- Java Swing
- Microsoft SQL Server 2025 Express
- Microsoft JDBC Driver 13.6.3
- SQL
- Visual Studio Code

## Стартиране на проекта

1. Инсталирайте Java JDK 17 и Microsoft SQL Server.
2. Изпълнете SQL скриптовете от папката sql последователно.
3. Конфигурирайте SQL Server да използва TCP порт 1433.
4. Копирайте JDBC authentication DLL файла в C:\JavaLib.
5. Отворете проекта във Visual Studio Code.

Компилиране:

```powershell
javac -encoding UTF-8 -cp "lib/*" -d out src/*.java
```

Стартиране:

```powershell
java "-Djava.library.path=C:\JavaLib" -cp "out;lib/*" Main
```

## База данни

- Име на базата данни: FootballDB
- Таблица: Players
- Първоначален брой футболисти: 15
- Автентикация: Windows Authentication

## Официален сайт за теглене на JDBC драйвър:
https://learn.microsoft.com/en-us/sql/connect/jdbc/download-microsoft-jdbc-driver-for-sql-server?utm_source=chatgpt.com