package threads;

public interface Runnable {                                      // our own copy of Java's Runnable, to show how simple it is:
    public abstract void run();                                  // one abstract method -> a functional interface, so lambdas work
}                                                                // Thread only accepts java.lang.Runnable, so the other classes use that one
