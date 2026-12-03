package bai1;

public class AppConfig {

    // bien instance duoc danh dau volatile de tranh loi reorder khi khoi tao:
    //1. cap phat bo nho
    //2.chay constructor de gan gia tri(appName,...)
    //3.gan dia chi vao instance
    private static volatile AppConfig instance;

    // cac thuoc tinh cau hinh, dung volatile de cac luong thay gia tri moi nhat
    private volatile String appName;
    private volatile String version;
    private volatile String logLevel;

    // constructor private de chan viec tao doi tuong tu ben ngoai
    private AppConfig() {
        this.appName = "MyApp";
        this.version = "1.0.0";
        this.logLevel = "INFO";
    }

    // khoi tao lazy + double-checked locking
    public static AppConfig getInstance() {
        // kiem tra lan 1: khong khoa, nhanh khi instance da ton tai
        if (instance == null) {
            // chi cho mot luong vao khoi tao tai mot thoi diem
            synchronized (AppConfig.class) {
                // kiem tra lan 2: tranh tao trung khi nhieu luong cung cho khoa
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public void setLogLevel(String logLevel) {
        this.logLevel = logLevel;
    }
}