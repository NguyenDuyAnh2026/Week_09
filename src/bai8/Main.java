package bai8;

public class Main {
    public static void main(String[] args) {

        Report report = new Report(
                "Annual Report",
                "Revenue increased by 20%"
        );

        // Chọn định dạng JSON
        ReportFormatter formatter = new JsonFormatter();

        ReportService service = new ReportService(formatter);

        String result = service.export(report);

        System.out.println(result);
    }
}