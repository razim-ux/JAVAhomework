package hw38;

public abstract class MediaItem {
    private String title;

    public MediaItem(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "MediaItem{" +
                "title='" + title + '\'' +
                '}';
    }

    public abstract void play();
}
