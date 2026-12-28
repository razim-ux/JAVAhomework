package hw38;

public class Task20 {
    public static void main(String[] args) {

        // new Document(); // Ошибка компиляции: Document — абстрактный класс,
        // его нельзя создать через new напрямую, потому что у абстрактного
        // метода render() нет реализации. Создать можно только наследников,
        // которые реализуют render() — например Invoice или Receipt.

        Document[] documents = {
                new Invoice(),
                new Receipt()
        };

        for (Document document: documents){
            document.describe();
            System.out.println(document.render());
        }
    }
}
