package bai2;

public class EmailNotification implements  Notification{
    @Override
    public void send(String msg) {
        // gia lap gui email
        System.out.println("[Email] Dang gui: " + msg);
    }
}
