package HM4;

import java.util.concurrent.CountDownLatch;

public class DeadLock {
    private static final CountDownLatch ready = new CountDownLatch(2);

    private static void lockBoth(Object first, Object second) {
        synchronized (first) {
            ready.countDown();

            try {
                ready.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            System.out.println(Thread.currentThread().getName()
                    + " waits for the lock");

            synchronized (second) {
                System.out.println("Both are locks");
            }
        }
    }

    public static void main(String[] args) {
        Object a = new Object();
        Object b = new Object();

        Thread thread1 = new Thread(() -> lockBoth(a, b), "Thread1");
        Thread thread2 = new Thread(() -> lockBoth(b, a), "Thread2");

        thread1.start();
        thread2.start();
    }
}