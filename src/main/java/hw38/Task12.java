package hw38;

public class Task12 {
    public static void main(String[] args) {
        Laptop laptop = new Laptop();
        laptop.register("123456");
        System.out.println(laptop.getSerial());
    }

    public static class Device {
        private String serial;


        protected void setSerial(String serial) {
            this.serial = serial;
        }
        public String getSerial(){
            return serial;
        }
    }

    public static class Laptop extends Device {
        void register(String serial) {
            setSerial(serial);
        }

    }


}
