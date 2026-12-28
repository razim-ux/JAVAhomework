package hw38;

public class Task16 {
    public static void main(String[] args) {
        Report[] reports = {
                new Report(),
                new PdfReport(),
                new HtmlReport()};

        for (Report r : reports) {
            System.out.println(r.generate());
        }
    }
}
