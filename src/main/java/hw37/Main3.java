package hw37;

public class Main3 {
    public static void main(String[] args) {
        System.out.println(IDGenerator.generateId());
        System.out.println(IDGenerator.generateId());
        System.out.println(IDGenerator.generateId());
        IDGenerator.reset();
        System.out.println(IDGenerator.generateId());
    }

    public static class IDGenerator {
        private static int nextId = 1;

        public static int generateId() {
            return nextId++;
        }

        public static void reset() {
            nextId = 1;
        }
    }
}
