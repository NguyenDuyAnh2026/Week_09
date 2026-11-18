package bai5;

import java.util.HashMap;
import java.util.Map;

public class AppSettings implements Cloneable {

    private String name;
    private Map<String, String> options;

    public AppSettings(String name, Map<String, String> options) {
        this.name = name;
        this.options = options;
    }

    @Override
    public AppSettings clone() {
        try {
            AppSettings copy = (AppSettings) super.clone();
            // deep copy: tao Map moi de ban sao khong dung chung voi ban goc
            copy.options = new HashMap<>(this.options);
            return copy;
        } catch (CloneNotSupportedException e) {
            // khong xay ra vi lop da implements Cloneable
            throw new AssertionError(e);
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOption(String key, String value) {
        options.put(key, value);
    }

    public void print() {
        System.out.println("Cau hinh " + name + ": " + options);
    }
}