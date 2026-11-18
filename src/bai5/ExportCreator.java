package bai5;

public abstract class ExportCreator {

    // factory method: lop con quyet dinh tao loai Export nao
    protected abstract Export createExport();

    // logic chung: tao doi tuong roi xuat
    public void doExport(String data) {
        Export export = createExport();
        export.export(data);
    }
}