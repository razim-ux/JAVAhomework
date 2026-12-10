package demo;

public class Task49 {
    public static void main(String[] args) {

    }

    public static class MyClass {
        int number = 0;
        MyClass next = this;

        void create(int n) {
            int i;
            MyClass A = this;
            MyClass B;

            for (i = 1; i <= n; i++) {
                B = new MyClass();
                A.next = B;
                B.number = A.number + 1;
                A = B;
            }
            A.next = this;
        }

        int get(int k) {
            int i;
            MyClass obj = this;
            for (i = 1; i <= k; i++) {
                obj = obj.next;
            }
            return obj.number;
        }
    }

    class Demo {
        public static void main(String[] args) {
            MyClass obj = new MyClass();
            obj.create(3);
            System.out.println("Проверка значения поля number");
            System.out.println("2-й после начального: " + obj.get(2)
            );
            System.out.println("4-й после начального: " + obj.get(4)
            );
            System.out.println("2-й объект после 1-го: " + obj.next.get(2)
            );
        }
    }
}
