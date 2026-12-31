package hw38;

public class VideoItem extends MediaItem {

    public VideoItem(String title) {
        super(title);
    }

    @Override
    public void play() {
        System.out.println("Видео");
    }

    @Override
    public String toString() {
        return "Видео: " + getTitle();
    }
}
