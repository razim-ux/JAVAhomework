package hw38;

import java.util.*;

public class Task21 {
    public static void main(String[] args) {

        List<String> cities = new ArrayList<>();
        cities.add("Уфа");
        cities.add("Москва");
        cities.add("Казань");
        cities.add("Питер");
        cities.add("Нефтекамск");

        System.out.println("До сортировки" + cities);


        Collections.sort(cities, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                char last1 = o1.charAt(o1.length() - 1);
                char last2 = o2.charAt(o2.length() - 1);
                return Character.compare(last1, last2);
            }

        });
        System.out.println("После сортировки" + cities);
        // Анонимный класс удобен тем, что правило сравнения нужно
        // только в этом одном месте. Не надо создавать отдельный
        // файл/класс с именем компаратора и загрязнять проект.
    }
}
