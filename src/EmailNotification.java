/**
 * Concrete Product.
 *
 * Represents a notification sent by Email.
 *
 * Factory Method role: Concrete Product.
 * Clean Code principle: Single Responsibility Principle (SRP) –
 * this class only knows how to send an Email notification.
 */
public class EmailNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an Email Notification...");
    }
}