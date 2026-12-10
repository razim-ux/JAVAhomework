package hw37;

public class Main100 {
    public static void main(String[] args) {
        Student student = new Student("Bob", 25, 20);
        student.getName();
        student.getAge();
        System.out.println(student);
        student.setAge(1000);
        System.out.println(student);
    }

    //Класс с полями
    public static class Student {
        private String name;
        private int age;
        private double averageMark;

        // Конструктор
        public Student(String name, int age, double averageMark) {
            this.name = name;
            this.age = age;
            this.averageMark = averageMark;
        }

        public String getName() {
            return name;
        }

        public void setName(int age) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            if (age >= 0 & age <= 120) {
                this.age = age;
            } else {
                System.out.println(" Возраст от 0 до 120 включительно");
            }
        }

        public double getAverageMark() {
            return averageMark;
        }

        public void setAverageMark(double averageMark) {
            if (averageMark >= 0 & averageMark <= 100) {
                this.averageMark = averageMark;
            } else {
                System.out.println("Диапазон вне значений 0-100");
            }
        }

        @Override
        public String toString() {
            return "Student{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    ", averageMark=" + averageMark +
                    '}';
        }
    }
}

