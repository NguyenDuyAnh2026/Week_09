package bai2;

public class SmsNotification implements Notification {

    @Override
    public void send(String msg) {
        // gia lap gui tin nhan sms
        System.out.println("[SMS] Dang gui: " + msg);
    }
}