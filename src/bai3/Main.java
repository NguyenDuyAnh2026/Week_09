package bai3;

public class Main {

    public static void main(String[] args) {

        // lay tham so cau hinh, mac dinh la "win" neu khong truyen
        String config = args.length > 0 ? args[0] : "win";

        // chon factory theo cau hinh, day la cho duy nhat biet lop cu the
        UIFactory factory;
        if (config.equalsIgnoreCase("win")) {
            factory = new WindowsFactory();
        } else if (config.equalsIgnoreCase("mac")) {
            factory = new MacFactory();
        } else {
            System.out.println("Cau hinh khong hop le: " + config);
            return;
        }

        // phan con lai chi dung interface, khong quan tam win hay mac
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();

        button.render();
        checkbox.render();
    }
}