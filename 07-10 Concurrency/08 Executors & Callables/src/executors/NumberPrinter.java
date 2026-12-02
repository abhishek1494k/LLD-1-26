package executors;

public class NumberPrinter implements Runnable {                 // ONE task that does all the work (prints 0..99)

    @Override
    public void run() {
        print(1);
    }

    void print(int i) {
        for (i = 0; i < 100; i++) {                              // parameter i is overwritten by the loop, so the 1 has no effect
            System.out.println(i +" "+ Thread.currentThread().getName());   // all 100 numbers come from the same thread
        }
    }
}
