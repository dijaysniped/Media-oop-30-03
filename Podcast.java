public class Podcast extends Audio {
    private String hostName;
    private int episodeNumber;

    public Podcast(String title, double fileSize, double duration, int bitrate, String artist,
                   String hostName, int episodeNumber) {
        super(title, fileSize, duration, bitrate, artist);
        this.hostName = hostName;
        this.episodeNumber = episodeNumber;
    }

    public void display() {
        super.display();
        System.out.println("Host: " + hostName + ", Episode: " + episodeNumber);
    }

    public String toString() {
        return "Podcast";
    }
}