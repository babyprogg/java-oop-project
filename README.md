# Conference Room Booking System

Система бронирования конференц-залов, реализованная с использованием принципов ООП, паттернов проектирования и архитектуры многослойного backend-приложения.

---

## 🧱 OOP Principles Demonstrated

### **1. Encapsulation**

- Все модели (`User`, `Room`, `Booking`) используют приватные поля.
- Доступ осуществляется через публичные геттеры/сеттеры.
- Пример: `Room.java` — данные о зале скрыты и контролируемо доступны.

### **2. Inheritance**

- `Admin` и `Client` наследуются от абстрактного класса `User`.
- Общие свойства вынесены в родителя.
- Легко добавлять новые роли.

### **3. Polymorphism**

- Переопределённые методы типа `getRole()` и `getDisplayName()`.
- Поведение пользователей отличается в зависимости от роли.
- Полиморфизм задействован в авторизации и логике работы.

### **4. Abstraction**

- Абстракция через базовый класс `User`.
- Интерфейсы `Observer` и `Subject` скрывают детали уведомлений.
- Код остаётся чистым и расширяемым.

---

## 🧩 Design Patterns Implemented

### **1. Singleton Pattern**

- `DatabaseConnection.java`
- Один экземпляр подключения к БД.
- Thread-safe реализация.
- Централизованный доступ к базе.

### **2. Factory Pattern**

- `UserFactory.java`
- Создание `Admin` или `Client` объектов по типу пользователя.
- Удобно добавлять новые user-типы.

### **3. Observer Pattern**

- `Observer` + `Subject`
- `BookingNotificationService` — наблюдаемый объект.
- `EmailNotificationObserver`, `SMSNotificationObserver` — наблюдатели.
- Используется для уведомлений о бронированиях.

---

## 📂 Project Structure

backend/
├── src/
│ ├── main/
│ │ ├── java/
│ │ │ └── com/conferencebooking/
│ │ │ ├── model/
│ │ │ │ ├── User.java
│ │ │ │ ├── Client.java
│ │ │ │ ├── Admin.java
│ │ │ │ ├── Room.java
│ │ │ │ └── Booking.java
│ │ │ ├── repository/
│ │ │ │ ├── UserRepository.java
│ │ │ │ ├── RoomRepository.java
│ │ │ │ └── BookingRepository.java
│ │ │ ├── service/
│ │ │ │ ├── AuthService.java
│ │ │ │ ├── BookingService.java
│ │ │ │ └── BookingNotificationService.java
│ │ │ ├── controller/
│ │ │ │ ├── AuthController.java
│ │ │ │ ├── RoomController.java
│ │ │ │ └── BookingController.java
│ │ │ ├── factory/
│ │ │ │ └── UserFactory.java
│ │ │ ├── singleton/
│ │ │ │ └── DatabaseConnection.java
│ │ │ └── observer/
│ │ │ ├── Observer.java
│ │ │ ├── Subject.java
│ │ │ ├── EmailNotificationObserver.java
│ │ │ └── SMSNotificationObserver.java
│ │ └── resources/
│ │ └── log4j2.xml
│ └── test/
│ └── java/com/conferencebooking/
│ ├── model/
│ ├── factory/
│ └── observer/
└── pom.xml

---

## 🚀 Key Features

### **1. User Management**

- Авторизация и регистрация.
- Разделение ролей: Admin / Client.
- Доступ к функционалу согласно роли.

### **2. Room Booking System**

- Просмотр конференц-залов.
- Бронирование зала с датой и временем.
- Проверка доступности.
- История бронирований клиента.

### **3. Notification System**

- Email-уведомления.
- SMS-уведомления.
- Реализовано с использованием Observer.

### **4. Search & Filter**

- Поиск залов по вместимости.
- Фильтрация по доступности.
- Сортировка по емкости/названию.

### **5. Logging**

- Log4J2 с отдельными файлами для ошибок и действий.
- Гибкие уровни логирования.

---

## 🛠 Technologies Used

- **Java 17+**
- **Spring Boot 3**
- **PostgreSQL**
- **Log4J 2**
- **JUnit 5**
- **Maven**

---

## 🗄 Database Schema

### Основные таблицы:

- `users` — клиенты и администраторы
- `rooms` — конференц-залы: название, вместимость, описание
- `bookings` — бронирования
- `notifications` — отправленные уведомления

---

## 📘 Javadoc Documentation

Каждый класс имеет:

- Назначение
- Теги `@author`, `@since`
- Метод-level Javadoc
- Описание использования паттернов

---

## 🧪 Testing

Проект покрыт тестами:

- Модели (User, Room, Booking)
- Factory Pattern
- Observer Pattern
- Repository CRUD
- BookingService (логика)

Запуск тестов:
mvn test

---

## ▶️ How to Run

1. Установить PostgreSQL
2. Создать таблицы через SQL-скрипты
3. Настроить подключение в `DatabaseConnection.java`
4. Собрать проект:

mvn clean install

5. Запуск приложения:

mvn spring-boot:run

---

## 📡 API Endpoints

### **Authentication**

- POST `/api/auth/register`
- POST `/api/auth/login`

### **Rooms**

- GET `/api/rooms`
- POST `/api/rooms` (admin)

### **Bookings**

- POST `/api/bookings`
- GET `/api/bookings/user/{id}`

---

## 🎓 Academic Requirements Checklist

✅ OOP: Encapsulation, Inheritance, Polymorphism, Abstraction  
✅ Singleton, Factory, Observer  
✅ Авторизация и роли  
✅ CRUD  
✅ Логирование  
✅ Уведомления  
✅ Тесты  
✅ Javadoc  
✅ PostgreSQL  
✅ REST API
