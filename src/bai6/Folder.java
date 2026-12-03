package bai6;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemItem {
    private String name;
    private String path;
    private List<FileSystemItem> children;

    public Folder(String name, String path) {
        this.name = name;
        this.path = path;
        this.children = new ArrayList<>();
    }

    public void add(FileSystemItem item) {
        children.add(item);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "Folder: " + name);

        for (FileSystemItem item : children) {
            item.print(indent + "  ");
        }
    }

    @Override
    public String getPath() {
        return path;
    }
}