package threads;

// Class demo: sequential vs concurrent execution
public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println(String.valueOf(Runtime.getRuntime().availableProcessors()));   // number of CPU cores = how many threads can run truly in parallel

        System.out.println(Thread.currentThread().getName());    // SEQUENTIAL part: prints "main", the thread running main()
        System.out.println("Hello World");                       // runs right after, in order

        NumberPrinter printer = new NumberPrinter();             // a task that prints 1..3 slowly
        Thread t = new Thread(printer);                          // thread object created, not running yet

        t.start();                                               // start() = NEW thread (Thread-0) calls run(); main continues immediately
        // t.run();                                              // run() would just be a normal call on main -> no new thread, sequential

        // for(int i = 1; i <= 3; i++) {                         // (old sequential version kept for comparison)
        //  Thread.sleep(1000);
        //  System.out.println(i);
        // }

        for (int i = 1; i <= 100; i++) {                         // CONCURRENT part: 100 threads
            IndividualNumberPrinter inp = new IndividualNumberPrinter(i);   // each task prints only its own number
            Thread thread = new Thread(inp);
            thread.start();                                      // order of output is NOT guaranteed: the OS schedules threads
        }

        System.out.println("--- END ---");                       // main reaches here while other threads are still printing
        // add t.join() before this line to make it always print after Thread-0
    }
}
