package hw38;

import java.util.Arrays;
import java.util.Comparator;

public class Task22 {
    public static void main(String[] args) {
        MediaItem[] library = {
                new AudioTrack("звук"),
                new VideoItem("видео"),
                new VideoItem("рок"),
                new VideoItem("кино"),
        };
        System.out.println("--- До сортировки ---");
        for (MediaItem lib : library) {
            System.out.println(lib.toString());
            lib.play();
        }
        Arrays.sort(library, new Comparator<MediaItem>() {
            @Override
            public int compare(MediaItem o1, MediaItem o2) {
                return o1.getTitle().compareTo(o2.getTitle());
            }
        });

        System.out.println("--- После сортировки ---");
        for (MediaItem lib : library) {
            System.out.println(lib.toString());
        }
    }
}
