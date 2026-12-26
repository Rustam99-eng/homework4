public class DeadLock {
    private static final Object lockA = new Object();
    private static final Object lockB = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("Поток 1: пытается захватить lockA");
            synchronized (lockA) {
                System.out.println("Поток 1: захватил lockA");
                try { Thread.sleep(100); } catch (InterruptedException e) { }
                System.out.println("Поток 1: пытается захватить lockB");
                synchronized (lockB) {
                    System.out.println("Поток 1: захватил lockB");
                }
            }
        }, "Thread-1");

        Thread t2 = new Thread(() -> {
            System.out.println("Поток 2: пытается захватить lockB");
            synchronized (lockB) {
                System.out.println("Поток 2: захватил lockB");
                try { Thread.sleep(100); } catch (InterruptedException e) { }
                System.out.println("Поток 2: пытается захватить lockA");
                synchronized (lockA) {
                    System.out.println("Поток 2: захватил lockA");
                }
            }
        }, "Thread-2");

        t1.start();
        t2.start();


    }
}
