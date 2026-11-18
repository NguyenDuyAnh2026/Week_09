package bai5;

public class PdfExportCreator extends ExportCreator {

    @Override
    protected Export createExport() {
        return new PdfExport();
    }
}