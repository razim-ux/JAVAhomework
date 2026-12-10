package hw38;

public class Task11 {
    public static void main(String[] args) {
        Publication[] item = {
                new EBook("ебук"),
                new AudioBook("аудио")
        };
    }

    public static class Publication {
        String title;

        // Конструктор, чтобы задавать название
        public Publication(String title) {
            this.title = title;
        }

        // Базовый метод
        public String getType() {
            return "Просто публикация"; // По умолчанию
        }
    }

    public static class EBook extends Publication {

        public EBook(String title) {
            super(title);
        }


        @Override
        public String getType() {
            return "электронная книга";
        }
    }

    public static class AudioBook extends Publication {

        public AudioBook(String title) {
            super(title);
        }

        @Override
        public String getType() {
            return "аудиокнига";
        }
    }

}
