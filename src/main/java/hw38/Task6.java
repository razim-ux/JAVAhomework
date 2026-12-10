package hw38;

public class Task6 {
    public static void main(String[] args) {
        CoffeeOrder cofeeOrder = new CoffeeOrder();
        CoffeeOrder cofeeOrder1 = new CoffeeOrder("Американо");
        CoffeeOrder cofeeOrder2 = new CoffeeOrder("Латте", 250);
        CoffeeOrder cofeeOrder3 = new CoffeeOrder("Капучино", 200.0, 2);

        System.out.println(cofeeOrder.getTotal());
        System.out.println(cofeeOrder1.getTotal());
        System.out.println(cofeeOrder2.getTotal());
        System.out.println(cofeeOrder3.getTotal());

    }

    public static class CoffeeOrder {
        String drink;
        double price;
        int quantity;

        CoffeeOrder() {
            this.drink = "Unknown";
            this.price = 0.0;
            this.quantity = 0;

        }

        CoffeeOrder(String drink) {
            this.drink = drink;
        }

        CoffeeOrder(String drink, double price) {
            this.drink = drink;
            this.price = price;
        }

        CoffeeOrder(String drink, double price, int quantity) {
            this.drink = drink;
            this.price = price;
            this.quantity = quantity;
        }

        double getTotal() {
            return price * quantity;
        }

    }

}
