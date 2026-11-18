package bai5;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // 1. Singleton: hai lan lay phai la cung mot doi tuong
        Logger l1 = Logger.getInstance();
        Logger l2 = Logger.getInstance();
        l1.log("Kiem tra Singleton");
        System.out.println("Cung mot doi tuong: " + (l1 == l2));
        System.out.println();

        // 2. Factory Method: main khong new PdfExport / ExcelExport
        ExportCreator creator = new PdfExportCreator();
        creator.doExport("Bao cao thang 10");
        creator = new ExcelExportCreator();
        creator.doExport("Bang luong");
        System.out.println();

        // 3. Adapter: he thong moi chi biet interface Player
        Player player = new PlayerAdapter(new OldPlayer());
        player.play("nhac.mp3");
        System.out.println();

        // 4. Prototype: sua ban sao, ban goc phai giu nguyen
        Map<String, String> options = new HashMap<>();
        options.put("theme", "sang");
        options.put("ngonNgu", "vi");
        AppSettings goc = new AppSettings("Mac dinh", options);

        AppSettings banSao = goc.clone();
        banSao.setName("Tuy chinh");
        banSao.setOption("theme", "toi");

        goc.print();
        banSao.print();
    }
}