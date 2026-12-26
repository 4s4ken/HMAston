package HM4;

import java.util.concurrent.Semaphore;

public class AlternatingNumbers {

    private static void printNum(int number, Semaphore in, Semaphore out) {
        while (true) {
            in.acquireUninterruptibly();
            System.out.println(number);
            out.release();
        }
    }

    public static void main(String[] args) {
        Semaphore first = new Semaphore(1);
        Semaphore second = new Semaphore(0);

        Thread thread1 = new Thread(() -> printNum(1, first, second), "Thread-1");
        Thread thread2 = new Thread(() -> printNum(2, second, first), "Thread-2");

        thread1.start();
        thread2.start();
    }
}