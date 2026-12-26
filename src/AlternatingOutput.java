public class AlternatingOutput {
    private static final Object monitor = new Object();
    private static boolean turn = true; // true — ход потока 1 ("1"), false — ход потока 2 ("2")

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            while (true) {
                synchronized (monitor) {
                    while (!turn) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.print("1 ");
                    turn = false;
                    monitor.notify();
                }
            }
        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            while (true) {
                synchronized (monitor) {
                    while (turn) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.print("2 ");
                    turn = true;
                    monitor.notify();
                }
            }
        }, "Thread-2");

        t1.start();
        t2.start();
    }
}
