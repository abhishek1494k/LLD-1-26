package threads;

// Class demo: one long task + 100 tiny tasks, all on their own threads
public class Client {

    public static void main(String args[]) throws InterruptedException {
        System.out.println("hello");                             // printed by main first

        NumberPrinter numberPrinter = new NumberPrinter();       // task: print 1..3 with 2 s pauses
        Thread t = new Thread(numberPrinter);
        t.start();                                               // runs in the background; main does not wait

        for (int i = 1; i <= 100; i++) {
            IndividualNumberPrinter inp = new IndividualNumberPrinter(i);
            Thread t2 = new Thread(inp);                         // new variable name: reusing "t" here would be a duplicate-variable compile error
            t2.start();                                          // 100 threads -> numbers come out in a random order
        }

        System.out.println("Hello");                             // can appear in the middle of the numbers
    }
}
