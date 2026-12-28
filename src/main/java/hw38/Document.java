package hw38;

public abstract class Document {
    abstract String render();

    public void describe() {
        System.out.println("Документ");
    }
}
