import java.util.Scanner;

public class GFG {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose notification type (email/sms): ");
        String choice = scanner.nextLine().trim().toLowerCase();

        NotificationFactory factory;

        if (choice.equals("email")) {
            factory = new EmailNotificationFactory();
        } else if (choice.equals("sms")) {
            factory = new SMSNotificationFactory();
        } else {
            System.out.println("Unknown notification type.");
            scanner.close();
            return;
        }

        Client client = new Client(factory);
        client.sendNotification();

        scanner.close();
    }
}