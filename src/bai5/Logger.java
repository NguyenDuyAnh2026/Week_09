package bai5;

public class Logger {

    // dung holder: lazy va an toan da luong nho co che nap lop cua JVM
    private static class Holder {
        static final Logger INSTANCE = new Logger();
    }

    // constructor private de chan new tu ben ngoai
    private Logger() {
    }

    public static Logger getInstance() {
        return Holder.INSTANCE;
    }

    public void log(String msg) {
        System.out.println("[LOG] " + msg);
    }
}