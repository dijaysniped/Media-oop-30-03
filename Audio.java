public class Audio extends Media {
    private int bitrate;
    private String artist;

    public Audio(String title, double fileSize, double duration, int bitrate, String artist) {
        super(title, fileSize, duration);
        this.bitrate = bitrate;
        this.artist = artist;
    }

    public void display() {
        super.display();
        System.out.println("Bitrate: " + bitrate + ", Artist: " + artist);
    }

    public void test(int x) {
        System.out.println("Test method in Audio with value: " + x);
    }

    public String toString() {
        return "Audio file";
    }
}