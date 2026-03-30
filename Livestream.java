public class Livestream {
    private Video video; 
    private boolean isLive;
    private String streamerName;

    public Livestream(String title, double fileSize, double duration, int frameRate, int resolution, boolean isLive, String streamerName) {
        video = new Video(title, fileSize, duration, frameRate, resolution);
        this.isLive = isLive;
        this.streamerName = streamerName;
    }

    public void display() {
        video.display();
        System.out.println("Live: " + isLive + ", Streamer: " + streamerName);
    }
}