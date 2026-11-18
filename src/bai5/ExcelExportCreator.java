package bai5;

public class ExcelExportCreator extends ExportCreator {

    @Override
    protected Export createExport() {
        return new ExcelExport();
    }
}