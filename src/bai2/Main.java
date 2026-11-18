package bai2;

public class Main {

    public static void main(String[] args) {

        // chon ung dung cu the, kieu khai bao la lop truu tuong
        NotificationApp app = new EmailApp();
        app.notifyUser("Don hang cua ban da duoc xac nhan");

        // doi sang kenh sms chi can doi dong khoi tao
        app = new SmsApp();
        app.notifyUser("Ma OTP cua ban la 123456");
    }
}