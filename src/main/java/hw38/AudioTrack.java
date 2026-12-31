package hw38;

public class AudioTrack extends MediaItem {

    public AudioTrack(String title) {
        super(title);
    }

    @Override
    public void play() {
        System.out.println("Аудио");
    }

    @Override
    public String toString() {
        return "Аудио: " + getTitle();
    }
}
