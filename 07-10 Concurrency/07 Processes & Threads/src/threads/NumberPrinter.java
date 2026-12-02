package threads;

public class NumberPrinter implements java.lang.Runnable {       // java.lang.Runnable written in full because this package has its own Runnable interface

    @Override
    public void run() {                                          // run() cannot throw checked exceptions...
        try {
            print(1);
        } catch (InterruptedException e) {                       // ...so the InterruptedException from sleep() is caught here
            throw new RuntimeException(e);
        }
    }

    void print(int i) throws InterruptedException {
        for(i=1; i<=3; i++){                                     // the parameter i is overwritten by the loop (always starts at 1)
            Thread.sleep(2000);                                  // pause THIS thread 2 s -> other threads keep running meanwhile
            System.out.println(i);
        }
    }
}
