# 📢 Notification Service

This project demonstrates how to design a **Notification Service** using three core design patterns:

- **Strategy Pattern (Behavioral)**
- **Factory Pattern (Creational)**
- **Facade Pattern (Structural)**

---

## ⚙️ Design Patterns Used

### 1. Strategy Pattern (Behavioral)

**Definition:**
> Define a family of algorithms (or behaviors), encapsulate each one in its own class, and make them interchangeable at runtime.

**In our code:**
- `Sender` → common interface.
- `EmailSender`, `SmsSender`, `PushSender` → different strategies for sending notifications.
- At runtime, the correct strategy is picked depending on the channel.

**Why:**
- Easy to add a new channel (e.g., `WhatsAppSender`) without touching existing code.
- Each sending logic is isolated → cleaner, maintainable, and testable.

---

### 2. Factory Pattern (Creational)

**Definition:**
> A Factory centralizes creation logic, deciding which concrete implementation to return, and hides that logic from the client.

**In our code:**
- `SenderFactory` exposes `forChannel(Channel ch)` to return the right `Sender`.
- The client (`NotificationService`) never directly creates a sender.

**Why:**
- Centralizes creation logic in one place.
- Future changes in sender instantiation (dependencies, config) affect only the factory, not the client.
- The client (NotificationService) doesn’t new EmailSender() or new SmsSender() — it just asks the factory.

---

### 3. Facade Pattern (Structural)

**Definition:**
> Facade provides a simplified, unified interface to a set of interfaces in a subsystem. It hides complexities and exposes a single entry point.

**In our code:**
- **Subsystems:** `EmailSender`, `SmsSender`, `PushSender`, `SenderFactory`.
- **Facade:** `NotificationService` → hides all details of channel selection and sending.

**Why:**  
Clients just call:

```text
notificationService.send(user, template);
```


```text
    +--------------------+
    | NotificationService|   (Facade)
    +--------------------+
              |
              |  send(user, template)
              v
    +--------------------+
    | SenderFactory      |   (Factory)
    +--------------------+
              |
              | forChannel(template.channel)
              v
+----------------+   +---------------+   +---------------+
| EmailSender    |   | SmsSender     |   | PushSender    |
+----------------+   +---------------+   +---------------+
     (Strategy)           (Strategy)           (Strategy)
     send(...)            send(...)            send(...)

```