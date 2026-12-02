package synchronization;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// Class demo: Adder adds 1..100 and Subtractor subtracts 1..100 on the SAME Value -> expected final value 0
public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        Value value = new Value(0);                              // the shared data both threads change
        Lock lock = new ReentrantLock();                         // ONE lock object shared by both tasks (needed if you switch to Option 2)

        Adder adder = new Adder(value, lock);                    // both tasks get the same Value and the same lock
        Subtractor subtractor = new Subtractor(value, lock);

        ExecutorService executor = Executors.newFixedThreadPool(2);   // 2 threads -> adder and subtractor really run together
        try {
            Future<Void> adderFuture = executor.submit(adder);   // Callable<Void>: returns nothing, but get() lets us WAIT for it
            Future<Void> subtractorFuture = executor.submit(subtractor);

            adderFuture.get();                                   // wait until the adder is done
            subtractorFuture.get();                              // wait until the subtractor is done
            System.out.println("Final value: " + value.getX());  // with the lock: always 0; remove the lock and it is random (race condition)
        } finally {
            executor.shutdown();                                 // in finally so the pool stops even if get() throws
        }
    }
}
