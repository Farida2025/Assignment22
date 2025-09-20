/**
 * Client class.
 *
 * Works with Notification objects through a factory.
 * The client does not know which specific type of notification it is using.
 *
 * Factory Method role: Uses the Creator interface to obtain products.
 * Clean Code principles:
 * - DIP: depends on Notification abstraction, not a concrete class.
 * - SRP: only handles using the Notification, not creating it.
 */
public class Client {
    private final Notification notification;

    public Client(NotificationFactory factory) {
        this.notification = factory.createNotification();
    }

    public void sendNotification() {
        notification.notifyUser();
    }
}