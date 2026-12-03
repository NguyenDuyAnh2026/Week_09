package bai6;

public class Main {
    public static void main(String[] args) {

        // Tạo thư mục gốc
        Folder root = new Folder("root", "/root");

        // Tạo thư mục docs
        Folder docs = new Folder("docs", "/root/docs");

        // Tạo các file
        FileItem a = new FileItem(
                "a.txt", 12, "/root/docs/a.txt"
        );

        FileItem b = new FileItem(
                "b.txt", 8, "/root/docs/b.txt"
        );

        FileItem readme = new FileItem(
                "readme.md", 4, "/root/readme.md"
        );

        // Tạo shortcut trỏ đến file a
        Shortcut shortcut = new Shortcut("a-shortcut", a);

        // Thêm phần tử vào docs
        docs.add(a);
        docs.add(b);
        docs.add(shortcut);

        // Thêm phần tử vào root
        root.add(docs);
        root.add(readme);

        // In toàn bộ cây thư mục
        root.print("");
    }
}