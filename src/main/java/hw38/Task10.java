package hw38;

public class Task10 {
    public static void main(String[] args) {
        Contact c1 = new Contact("Ivan", "77777777");
        Contact c2 = new Contact("Bob", "111111");
        Contact copy = new Contact(c1);

        System.out.println("c1 == c2: " + (c1 == c2));
        System.out.println("c1.hasSameName(c2): " + (c1.hasSameName(c2)));

        System.out.println("c1 == copy: " + (c1 == copy));
        System.out.println("c1.hasSameName(copy): " + c1.hasSameName(copy));
        //c1 == c2 false, потому что == сравнивает адреса в памяти, а с1 и с2 это разные обьекты
        //c1.hasSameName(c2) сравнивает сами имена череЗ equals
    }

    public static class Contact {
        String name;
        String phone;

        Contact(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }

        Contact(Contact other) {
            this.name = other.name;
            this.phone = other.phone;
        }

        boolean hasSameName(Contact other) {
            return this.name.equals(other.name);
        }
    }
}
