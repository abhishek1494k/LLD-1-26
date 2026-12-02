package callables;

import java.util.concurrent.*;

// Class demo: Callable + Future = getting a RESULT back from a thread
// (Runnable's run() returns void; Callable's call() returns a value)
public class ClientA {

    public static void main(String[] args) throws ExecutionException, InterruptedException {   // get() throws both

        NumberMultiplier numberMultiplier = new NumberMultiplier(10);   // task: return 10 * 2 (nothing runs yet)
        NumberMultiplier numberMultiplier1 = new NumberMultiplier(20);  // task: return 20 * 2
        ExecutorService ex = Executors.newFixedThreadPool(2);    // 2 reusable threads, so both tasks run at the same time

        // execute(Runnable)        -> no result, returns void
        // submit(Callable/Runnable) -> returns a Future (a "receipt" for the result)
        Future<Integer> future1 = ex.submit(numberMultiplier);   // returns immediately, the task runs in the background
        Future<Integer> future2 = ex.submit(numberMultiplier1);  // second task starts on the other pool thread

        System.out.println("Hello");                             // prints first: main did not wait for the tasks

        int val = future1.get();                                 // BLOCKING: main waits here until task 1 has returned 20
        int val2 = future2.get();                                // waits for task 2 (40)
        ex.shutdown();                                           // stop accepting new tasks (without this the program never ends)
        ex.awaitTermination(5, TimeUnit.SECONDS);        // wait up to 5 s for the pool threads to finish
        System.out.println(val);                                 // 20
        System.out.println(val2);                                // 40
    }
}
