package notification_factory;

public class EmailNotification implements Notification {

    @Override
    public void sendNotification() {
        System.out.println("Notification type: EMAIL");
    }
    
}
