package notification_factory;

public class NotificationFactory {
    public static Notification getNotificationType(String type){
        switch (type.toUpperCase()) {
            case "EMAIL":
                return new EmailNotification();
                
            case "PUSH":
                return new PushNotification();
                
            case "SMS":
                return new SMSNotification();

            default:
                throw new IllegalArgumentException("Illegal type of Notification: " + type);
        }
    }
}
