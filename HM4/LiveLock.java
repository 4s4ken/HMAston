package HM4;

import java.util.concurrent.Exchanger;

public class LiveLock {
    private static final Exchanger<String> meeting = new Exchanger<>();

    private static void pass() {
        String side = "left";
        String name = Thread.currentThread().getName();

        try {
            while (side.equals(meeting.exchange(side))) {
                side = side.equals("left") ? "right" : "left";
                System.out.println(name + " moves " + side);
                Thread.sleep(300);
            }
            System.out.println(name + " ends his way");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        new Thread(LiveLock::pass, "Thread1").start();
        new Thread(LiveLock::pass, "Thread2").start();
    }
}
