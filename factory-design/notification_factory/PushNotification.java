package notification_factory;

public class PushNotification implements Notification {

    @Override
    public void sendNotification() {
        System.out.println("Notification type: PUSH");
    }
    
}
