/**
 * Concrete Product.
 *
 * Represents a notification sent by SMS.
 *
 * Factory Method role: Concrete Product.
 * Clean Code principle: SRP –
 * this class only knows how to send an SMS notification.
 */
public class SMSNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an SMS Notification...");
    }
}