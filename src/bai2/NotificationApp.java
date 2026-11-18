package bai2;

public abstract class NotificationApp {

    // factory method: lop con quyet dinh tao loai Notification nao
    protected abstract Notification createNotification();

    // logic chung: lay doi tuong tu factory method roi gui
    public void notifyUser(String msg) {
        Notification notification = createNotification();
        notification.send(msg);
    }
}