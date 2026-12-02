package addersubtractor;

public class Adder implements java.lang.Runnable {                // a TASK: implementing Runnable means "this can run on a thread"
    @Override
    public void run() {                                           // the code the thread executes after start()
        System.out.println("I am the Adder class");
    }
}
