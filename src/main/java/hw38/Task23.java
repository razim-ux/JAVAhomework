package hw38;

public class Task23 {
    public static void main(String[] args) {
        BaseOrder3 order = new OnlineOrder3();
        //выводится 0.05 потому что тип данных BaseOrder3 и идет обрашение к полю
        System.out.println(order.discount);
        //выводится 0.1 потому что вызывается метод обьекта OnlineOrder3
        System.out.println(order.getDiscount());
    }

    public static class BaseOrder1 {
        double total;

        public BaseOrder1(double total) {
            this.total = total;
        }
    }
    /*Как понимаю тут отсутствие супер и выдает ошибку компиляции
    public static class OnlineOrder1 extends BaseOrder1{

    public OnlineOrder1(double total){
       this.total = total;
}
    }*/

    //исправленный вариант
    public static class OnlineOrder1 extends BaseOrder1 {
        public OnlineOrder1(double total) {
            super(total);
        }
    }

    public static class BaseOrder2 {
        private double total;

        public BaseOrder2(double total) {
            this.total = total;
        }

        protected double getTotal() {
            return total;
        }
    }

    /* С ошибкой, из за того что поле private, напрямую обратиться нельзя.
    public static class OnlineOrder2 extends BaseOrder2{

    public OnlineOrder2(double total){
    super(total);
    }
    void showTotal(){
    System.out.println(total);
    }
    }
     */

    //Исправленный вариант
    public static class OnlineOrder2 extends BaseOrder2 {
        public OnlineOrder2(double total) {
            super(total);
        }

        void showTotal() {
            System.out.println(getTotal());
        }
    }

    public static class NewReport {

        public void generate() {
            System.out.println("NewReport");
        }
    }

    public static class ChildNewReport extends NewReport {

        /* Ошибка потому что разные названия методов, аннотация как понимаю требует наследовать метод родителя
        @Override
         public void Generate(){
             System.out.println("ChildNewReport");
             }з
         */
        @Override
        public void generate() {
            System.out.println("ChildNewReport");
        }
    }

    public static class BaseOrder3 {
        double discount = 0.05;

        public double getDiscount() {
            return discount;
        }
    }

    public static class OnlineOrder3 extends BaseOrder3 {
        double discount = 0.10;

        @Override
        public double getDiscount() {
            return discount;
        }

    }
}
