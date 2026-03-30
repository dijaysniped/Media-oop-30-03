public class Demo {
    public static void main(String[] args) {

        Audio a = new Audio("Song", 5.5, 3.2, 320, "Ali");
        Podcast p = new Podcast("Tech Talk", 10.2, 50, 256, "Host1", "Ahmed", 12);
        Video v = new Video("Movie", 700, 120, 60, 1080);
        LiveStream l = new LiveStream("Gaming", 0, 180, 60, 1080, true, "StreamerX");

        System.out.println("---- Audio ----");
        a.display();

        System.out.println("\n---- Podcast ----");
        p.display();

        System.out.println("\n---- Video ----");
        v.display();

        System.out.println("\n---- LiveStream ----");
        l.display();
    }
}