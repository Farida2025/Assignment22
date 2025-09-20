/**
 * Factory interface (Creator).
 *
 * Declares the factory method for creating Notification objects.
 *
 * Factory Method role: Creator.
 * Clean Code principle: Dependency Inversion Principle (DIP) –
 * clients depend on this abstraction, not on concrete implementations.
 */
public interface NotificationFactory {
    Notification createNotification();
}