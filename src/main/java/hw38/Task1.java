package hw38;

import java.util.ArrayList;

public class Task1 {
    public static void main(String[] args) {
        ArrayList<Order> orders = new ArrayList<>();
        orders.add(new Order(1, 5100));
        orders.add(new Order(2, 250));
        orders.add(new Order(3, 750));

        System.out.println("Список всех заказов");
        for (Order o: orders){
            int id = o.id;
            double amount = o.amount;
            System.out.println("Номер заказа: " + id);
            System.out.println("Сумма заказа: " + amount);
        }
        Order maxOrder = orders.get(0);
        for (Order o: orders){
            if (o.amount > maxOrder.amount){
                maxOrder = o;
            }
        }
        System.out.println("Заказ с макисмальной суммой: " + "id = " + maxOrder.id);

    }

    public static class Order {
        int id;
        double amount;

        public Order(int id, double amount) {
            this.id = id;
            this.amount = amount;
        }

        @Override
        public String toString() {
            return "Order{" +
                    "id=" + id +
                    ", amount=" + amount +
                    '}';
        }
    }
}
