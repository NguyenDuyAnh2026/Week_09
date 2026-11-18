package bai5;

public class PdfExport implements Export {

    @Override
    public void export(String data) {
        System.out.println("Xuat PDF: " + data);
    }
}