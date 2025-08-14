package notification_factory;

public class NotificationClient {
    public static void main(String[] args) {
        Notification push = NotificationFactory.getNotificationType("push");
        push.sendNotification();

        Notification email = NotificationFactory.getNotificationType("EMAIL");
        email.sendNotification();

        Notification sms = NotificationFactory.getNotificationType("SMS");
        sms.sendNotification();
    }
}
