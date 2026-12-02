package addersubtractor;

public class Subtractor implements java.lang.Runnable {           // second task, same idea as Adder
    @Override
    public void run() {                                           // runs on its own thread when started
        System.out.println("I am the Subtractor class");
    }
}
