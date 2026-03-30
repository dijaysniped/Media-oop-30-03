public class Media {
    private int testAttribute;
    private String title;
    private double fileSize;
    private double duration;

    public Media(String title, double fileSize, double duration) {
        this.title = title;
        this.fileSize = fileSize;
        this.duration = duration;
    }

    public void pause() {
        System.out.println("Media paused");
    }

    public void stop() {
        System.out.println("Media stopped");
    }

    public void play() {
        System.out.println("Playing media");
    }

    public void test() {
        System.out.println("Test method in Media");
    }

    public void display() {
        System.out.println("Title: " + title + ", Size: " + fileSize + ", Duration: " + duration);
    }

    public void setTestAttribute(int val) {
        testAttribute = val;
    }

    public int getTestAttribute() {
        return testAttribute;
    }

    public String toString() {
        return "Media: " + title;
    }
}