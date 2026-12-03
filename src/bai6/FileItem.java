package bai6;

public class FileItem implements FileSystemItem {
    private String name;
    private int size;
    private String path;

    public FileItem(String name, int size, String path) {
        this.name = name;
        this.size = size;
        this.path = path;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "File: "
                + name + " (" + size + "KB)");
    }

    @Override
    public String getPath() {
        return path;
    }
}