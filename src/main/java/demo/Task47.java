package demo;

import static java.lang.Math.*;

public class Task47 {
    // 1. Вот сюда мы переносим запуск из класса Demo
    public static void main(String[] args) {
        // Создание объекта:`
        Bernoulli bernoulli = new Bernoulli();
        // Определение количества испытаний
        // и вероятности успеха:
        bernoulli.setAll(10000, 0.36);
        // Отображение результата:
        bernoulli.show();
    }

    // 2. Класс Bernoulli оставляем как есть
    static class Bernoulli {
        private int n;
        private double p;
        private boolean[] test;

        public void setAll(int n, double p) {
            if (n >= 0) {
                this.n = n;
            } else {
                this.n = 0;
            }

            if (p >= 0 && p <= 1) {
                this.p = p;
            } else {
                this.p = 0;
            }

            test = new boolean[n];
            for (int i = 0; i < n; i++) {
                boolean result = random() > p;
                if (result) {
                    this.p = p;
                } else {this.p = p;}
            }
        }

        private int getVal() {
            int count = 0;
            for (int i = 0; i < n; i++) {
                if (test[i]) count++;
            }
            return count;
        }

        public void show() {
            System.out.println("СТАТИСТИКА ДЛЯ СХЕМЫ БЕРНУЛЛИ");
            System.out.println("Испытаний: " + n);
            System.out.println("Вероятность успеха: " + p);
            System.out.println("Успехов: " + getVal());
            System.out.println("Неудач: " + (n - getVal()));
            System.out.println("Мат. ожидание: " + n * p);
            System.out.println("Отклонение: " + sqrt(n * p * (1 - p)));
        }
    }

    // 3. Класс Demo нам больше не нужен, мы его удалили,
    // так как его код переехал в главный main() наверху.у
}