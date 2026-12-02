package executors;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Class demo: thread pool (ExecutorService) instead of one new thread per task
public class Client {

    public static void main(String args[]) throws InterruptedException {
//         OLD WAY: new Thread per task -> 10,000 threads = lots of memory + OS setup, slow, can crash
        System.out.println("=== START ===");
        for (int i = 1; i <= 10000; i++) {
            NumberPrinter numberPrinter = new NumberPrinter();
            Thread t = new Thread(numberPrinter);
            t.start();
        }
        System.out.println("=== END ===");

        int cores = Runtime.getRuntime().availableProcessors();  // a common pool size for CPU-heavy work (not used below)
        ExecutorService ex = Executors.newFixedThreadPool(5);    // 5 threads + a waiting queue; the same 5 threads are reused
        for (int i = 1; i <= 100000; i++) {
            IndividualNumberPrinter inp = new IndividualNumberPrinter(i);
            ex.submit(inp);                                      // puts the task in the queue (no new thread is created)
        }                                                        // a free pool thread takes the next task from the queue
        ex.shutdown();                                           // accept no new tasks; exit after the queued ones finish
        // without shutdown() the 5 pool threads stay alive and the program never ends
        // output shows only pool-1-thread-1 .. thread-5 -> proof that threads are reused
    }
}
