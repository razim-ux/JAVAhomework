package hw38;

public class KitchenAppliance extends Appliance {

    @Override
    public void start() {
        super.start();
        System.out.println("кухонный прибор запущен");
    }
}
