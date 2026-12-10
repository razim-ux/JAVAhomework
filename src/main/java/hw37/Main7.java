package hw37;

public class Main7 {
    public static void main(String[] args) {
        House house = new House(10);
        House.Room room = house.new Room(25.5, 3);
        room.printInfo();
    }

    public static class House {
        int number;

        public House(int number) {
            this.number = number;
        }

        public int getNumber() {
            return number;
        }

        public class Room {
            double area;
            int floor;

            public Room(double area, int floor) {
                this.area = area;
                this.floor = floor;
            }

            public double getArea() {
                return area;
            }

            public int getFloor() {
                return floor;
            }

            public void printInfo() {
                String data = toString();
                System.out.println("Номер дома: " + number + ", " + data);
            }

            @Override
            public String toString() {
                return "Room{" +
                        "area=" + area +
                        ", floor=" + floor +
                        '}';
            }
        }

        @Override
        public String toString() {
            return "House{" +
                    "number=" + number +
                    '}';
        }
    }
}
