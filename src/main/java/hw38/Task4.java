package hw38;

public class Task4 {
    public static void main(String[] args) {
        Room[] rooms = {
                new Room(3, 5),
                new Room(5, 5),
                new Room(10, 3),
                new Room(2, 20),
                new Room(6, 5),
        };
        Room maxArea = rooms[0];
        for (Room room : rooms) {
            if (room.floorArea() > maxArea.floorArea()) {
                maxArea = room;
            }
        }
        System.out.println("Комната с максимальной площадью: ");
        System.out.println("Ширина: " + maxArea.width + ", Длина: " + maxArea.length);
    }

    public static class Room {
        double width;
        double length;

        Room(double width, double length) {
            this.width = width;
            this.length = length;
        }

        public double floorArea() {
            return width * length;
        }

        public double perimeter() {
            return 2 * (width + length);
        }

        public void scale(double k) {
            this.width = this.width * k;
            this.length = this.length * k;
        }

        public boolean isSquare() {
            return width == length;
        }
    }
}
