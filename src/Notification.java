/**
 * Product interface.
 *
 * Defines a common contract for all types of notifications.
 *
 * Factory Method role: Abstract Product.
 * Clean Code principle: Hides implementation details.
 * Clients only depend on this interface, not on concrete classes (DIP).
 */
public interface Notification {
    void notifyUser();
}