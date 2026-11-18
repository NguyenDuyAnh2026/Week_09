package bai5;

public class ExcelExport implements Export {

    @Override
    public void export(String data) {
        System.out.println("Xuat Excel: " + data);
    }
}