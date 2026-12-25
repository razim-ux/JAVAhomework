package app;
import library.Librarian;

public class Main {
    public static void main(String[] args) {
        Librarian librarian = new Librarian();
        System.out.println(librarian.getName());
        //librarian.name; нельзя обратиться потому что поле name в другом классе приватное
    }
}
