package bai6;

public class Shortcut implements FileSystemItem {
    private String name;
    private FileSystemItem target;

    public Shortcut(String name, FileSystemItem target) {
        this.name = name;
        this.target = target;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "Shortcut: "
                + name + " -> " + target.getPath());
    }

    @Override
    public String getPath() {
        return target.getPath();
    }
}