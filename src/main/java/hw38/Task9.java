package hw38;

public class Task9 {
    public static void main(String[] args) {
        Badge badge = new Badge();
        Badge badge1 = new Badge();
        Badge badge2 = new Badge();

        System.out.println("ID: " + badge.id);
        System.out.println("ID: " + badge1.id);
        System.out.println("ID: " + badge2.id);

        System.out.println("Общее количество: " + Badge.getCreatedCount());
    }

    public static class Badge {
        int id;
        static int counter;//Поле принадлежит всему классу, а не каждому обьекту.

        Badge() {
            counter++;
            this.id = counter;
        }

        static int getCreatedCount() {
            return counter;
        }

    }
}
