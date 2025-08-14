package notification_factory;

public class SMSNotification implements Notification {

    @Override
    public void sendNotification() {
        System.out.println("Notification type: SMS");
    }
    
}
