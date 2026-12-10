package hw37;

public class Main1 {
    public static void main(String[] args) {
        Product product = new Product(20, 35.0, 35);
        product.printInfo();
    }

    public static class Product {
        private int code;
        private double price;
        private int quantity;

        public Product(int code, double price, int quantity) {
            this.code = code;
            this.price = price;
            this.quantity = quantity;
        }

        public int getCode() {
            return code;
        }

        public void setCode(int code) {
            this.code = code;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantuity) {
            this.quantity = quantity;
        }

        public double getTotalPrice(double price, int quantity) {
            return price * quantity;
        }
        public void printInfo(){
            System.out.println(toString() + " Общая стоимость: " + getTotalPrice(price, quantity));
        }

        @Override
        public String toString() {
            return "Product{" +
                    "code=" + code +
                    ", price=" + price +
                    ", quantity=" + quantity +
                    '}';
        }
    }
}

