package bai1;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        // tac vu cua moi luong: lay instance va in hashCode
        Runnable task = () -> {
            AppConfig config = AppConfig.getInstance();
            System.out.println(Thread.currentThread().getName()
                    + " -> hashCode = " + config.hashCode()); //ma dinh danh cua doi tuong
        };

        Thread t1 = new Thread(task, "Luong-1");
        Thread t2 = new Thread(task, "Luong-2");

        t1.start();
        t2.start();

        // cho ca hai luong chay xong roi moi ket thuc main
        t1.join();
        t2.join();

        // kiem tra them trong luong main
        System.out.println("main -> hashCode = " + AppConfig.getInstance().hashCode());
    }
}
