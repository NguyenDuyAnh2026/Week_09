package bai2;

public class SmsApp extends NotificationApp {

    @Override
    protected Notification createNotification() {
        // ung dung nay dung kenh sms
        return new SmsNotification();
    }
}