package executors;

public class IndividualNumberPrinter implements Runnable {       // a Runnable = a task ("job card"); run() returns nothing

    int num;

    public IndividualNumberPrinter(int num) {                    // each task carries the number it must print
        this.num = num;
    }

    @Override
    public void run() {                                          // runs on whichever pool thread picks this task
        System.out.println(num + " " + Thread.currentThread().getName());   // e.g. "42 pool-1-thread-3"
    }
}
