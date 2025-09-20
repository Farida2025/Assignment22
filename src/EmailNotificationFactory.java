/**
 * Concrete Factory.
 *
 * Creates an EmailNotification object.
 *
 * Factory Method role: Concrete Creator.
 * Clean Code principle: SRP –
 * this class is responsible only for creating EmailNotification instances.
 */
public class EmailNotificationFactory implements NotificationFactory {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}