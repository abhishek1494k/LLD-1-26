package threads;

public class IndividualNumberPrinter implements java.lang.Runnable {   // one tiny task = print one number

    int num;                                                     // each task object keeps its own number

    public IndividualNumberPrinter(int num) {
        this.num = num;
    }

    @Override
    public void run() {
        System.out.println(num + " "+ Thread.currentThread().getName() );   // shows which thread (Thread-5, Thread-17...) ran this task
    }
}
