public class Video extends Media {
    private int frameRate;
    private int resolution;

    public Video(String title, double fileSize, double duration, int frameRate, int resolution) {
        super(title, fileSize, duration);
        this.frameRate = frameRate;
        this.resolution = resolution;
    }

    public void display() {
        super.display();
        System.out.println("FrameRate: " + frameRate + ", Resolution: " + resolution);
    }
}