public class OrientationTask3_5 {
    public static void main(String[] args) {
        Clock clock1 = Clock.getInstance();
        clock1.setTime(15.5);

        Clock clock2 = Clock.getInstance();
        System.out.println("Clock 1 time: " + clock1.getTime());
        System.out.println("Clock 2 time: " + clock2.getTime());

        clock2.setTime(42.0);
        System.out.println("Updated time from clock 1: " + clock1.getTime());
    }
}