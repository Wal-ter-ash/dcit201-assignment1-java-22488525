// Name: Walter Oliver Quarshie
// Student ID: 22488525
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {

        // Create the notification service
        NotificationService service = new NotificationService();

        // Create a long SMS message (more than 160 characters)
        String longMessage = "This is a long SMS message that contains more than "
                + "one hundred and sixty characters. It demonstrates how the "
                + "notification system charges for every 160 characters or part "
                + "thereof. This message should cost GHS 0.10.";

        // Add different types of notifications
        service.add(new SmsNotification(
                "0241234567", longMessage));

        service.add(new EmailNotification(
                "walash@example.com",
                "Your registration has been confirmed."));

        service.add(new PushNotification(
                "tok_12345678",
                "You have a new notification."));

        // Add an SMS with an invalid phone number
        service.add(new SmsNotification(
                "123456789",
                "This message has an invalid phone number."));

        // Send all notifications
        System.out.println("===== SENDING NOTIFICATIONS =====");
        double totalCost = service.sendAll();

        // Display total cost
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n",
                totalCost);

        // Schedule valid notifications
        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");
        service.scheduleAll("2026-12-25 09:00");
    }
}