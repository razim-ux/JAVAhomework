package hw38;

public class Task5 {
    public static void main(String[] args) {
        Lamp lamp = new Lamp(50);
        System.out.println(lamp.averagePower(new int[0]));
        System.out.println(lamp.averagePower(new int[]{10, 2}));
    }

    public static class Lamp {
        private int brightness;

        Lamp(int brightness) {
            this.brightness = brightness;
        }

        public void setBrightness(int brightness) {
            // Без this тут параметр метода заменит поле класса
            // и как понимаю при создании обьекта не поменяется яркость, будет 0 все время
            this.brightness = brightness;
        }

        public int getBrightness() {
            return brightness;
        }

        public double averagePower(int[] values) {
            // Нужно для проверки, чтоб если вдруг передали 0, то программа не упала
            if (values.length == 0) {
                return 0;
            }
            int sum = 0;
            for (int v : values) {
                sum += v;
            }
            // Тут как написано в задании привести к double, чтоб не потярелась дробная часть
            // если не привести будет потеря ее, так как int только целое число.
            return (double) sum / values.length;
        }
    }
}
