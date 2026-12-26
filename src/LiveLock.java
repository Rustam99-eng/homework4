import java.util.concurrent.atomic.AtomicBoolean;

public class LiveLock {
    private static final AtomicBoolean resourceBusy = new AtomicBoolean(false);

    public static void main(String[] args) {
        Runnable task = () -> {
            String name = Thread.currentThread().getName();
            while (true) {
                // Если ресурс занят — уступаем
                if (resourceBusy.get()) {
                    System.out.println(name + ": ресурс занят, уступаю");
                    resourceBusy.set(false);   // "освобождаем" (меняем состояние)
                    Thread.yield();
                } else {
                    // Пытаемся занять
                    System.out.println(name + ": пытаюсь занять ресурс");
                    resourceBusy.set(true);    // "занимаем"
                    Thread.yield();
                }
            }
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        t1.start();
        t2.start();

    }
}
