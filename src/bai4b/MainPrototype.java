package bai4b;
import java.util.ArrayList;
import java.util.Arrays;

public class MainPrototype {

    public static void main(String[] args) {

        // template goc
        ReportTemplate template = new ReportTemplate(
                "Bao cao mau",
                "Cong ty ABC",
                new ArrayList<>(Arrays.asList("Gioi thieu", "Noi dung")));

        // sinh 2 ban sao tu template
        ReportTemplate r1 = template.clone();
        r1.setTitle("Bao cao doanh thu thang 10");
        r1.addSection("Doanh thu");

        ReportTemplate r2 = template.clone();
        r2.setTitle("Bao cao nhan su quy 3");
        r2.addSection("Nhan su");

        // in ra 3 bao cao de kiem tra
        template.print();
        r1.print();
        r2.print();
    }
}