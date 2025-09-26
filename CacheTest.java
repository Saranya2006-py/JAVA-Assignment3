package cacheexample;

public class CacheTest {
    public static void main(String[] args) {
        // Create a cache with max capacity of 5
        GenericCache<Integer, String> cache = new GenericCache<>(5);

        // Thread 1: Insert values
        Thread writer = new Thread(() -> {
            for (int i = 1; i <= 7; i++) {
                cache.put(i, "Value" + i);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        }, "Writer");

        // Thread 2: Read values
        Thread reader = new Thread(() -> {
            for (int i = 1; i <= 7; i++) {
                cache.get(i);
                try { Thread.sleep(150); } catch (InterruptedException e) {}
            }
        }, "Reader");

        // Thread 3: Remove some values
        Thread remover = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                cache.remove(i);
                try { Thread.sleep(200); } catch (InterruptedException e) {}
            }
        }, "Remover");

        // Start threads
        writer.start();
        reader.start();
        remover.start();

        try {
            writer.join();
            reader.join();
            remover.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Final state of cache
        System.out.println("Final " + cache.toString());
    }
}
