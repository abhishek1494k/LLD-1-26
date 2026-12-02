package addersubtractor;

// Class demo: run two tasks on separate threads, one after the other, using join()
public class Client {
    public static void main(String[] args) throws InterruptedException {   // join() can throw InterruptedException (checked)
        System.out.println("I am the main class");                // runs on the "main" thread

        Thread adderThread = new Thread(new Adder());             // wrap the Adder task in a Thread object (state NEW)
        adderThread.start();                                      // start() creates a new thread, which calls Adder.run()
        adderThread.join();                                       // main WAITS here until the adder thread finishes

        Thread subtractorThread = new Thread(new Subtractor());   // same for the Subtractor task
        subtractorThread.start();                                 // starts only after the adder is done (because of the join above)
        subtractorThread.join();                                  // main waits again -> output order is always main, Adder, Subtractor
        // remove both join() calls and the three lines can print in any order
    }
}
