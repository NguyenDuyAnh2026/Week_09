package bai2;

public class EmailApp extends NotificationApp {

    @Override
    protected Notification createNotification() {
        // ung dung nay dung kenh email
        return new EmailNotification();
    }
}