package hw38;

public class Task17 {
    public static void main(String[] args) {
        BaseConfig c = new AdvancedConfig();
        System.out.println(c.version);
        System.out.println(((AdvancedConfig) c).version);
        System.out.println(c.getVersion());
    }
}
