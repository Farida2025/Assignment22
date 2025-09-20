/**
 * Concrete Factory.
 *
 * Creates an SMSNotification object.
 *
 * Factory Method role: Concrete Creator.
 * Clean Code principle: SRP –
 * this class is responsible only for creating SMSNotification instances.
 */
public class SMSNotificationFactory implements NotificationFactory {
    @Override
    public Notification createNotification() {
        return new SMSNotification();
    }
}