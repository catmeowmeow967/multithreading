public class Main {
    public static void main(String[] args) {

        class SequentialThreads {

            private static final int THREAD_COUNT = 10;
            private static int current = 0;

            public static void main(String[] args) {
                Object lock = new Object();

                for (int i = 0; i < THREAD_COUNT; i++) {
                    final int threadId = i;
                    new Thread(() -> {
                        synchronized (lock) {
                            // Ждём своей очереди
                            while (threadId != current) {
                                try {
                                    lock.wait();
                                } catch (InterruptedException e) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                            // Работа потока
                            System.out.println("Поток " + threadId + ", итерация №" + (current+1));
                            // Передаём очередь следующему потоку
                            current++;
                            lock.notifyAll();
                        }

                    }).start();
                }
            }
        }

        SequentialThreads.main(args); // Запускаем потоки
    }
}