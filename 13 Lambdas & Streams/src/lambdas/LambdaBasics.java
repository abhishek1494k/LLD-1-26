package lambdas;

import java.util.function.*;

public class LambdaBasics {
    public static void main(String[] args) {
        // 1. Runnable as a lambda
        //    WHY: a Thread needs a Runnable = "the work to do". Runnable has only ONE
        //    method, run(). Earlier we wrote a whole class just to hold it:
        //        class Task implements Runnable {
        //            public void run() { System.out.println("Hello World"); }
        //        }
        //        Task task = new Task();          // create the work
        //        Thread t = new Thread(task);     // give the work to a thread
        //        t.start();                       // start the thread -> calls run()
        //    WHAT: since Runnable has one method, Java knows the lambda IS the body
        //    of run(). "()" = run() takes no parameters, "->" = here is the body.
        //    Same result, no extra class.
        Runnable task = () -> System.out.println("Hello Lambda World");
        Thread t = new Thread(task);
        t.start();

        // 2. Our own functional interface: one interface, many behaviours
        Calculator add = (a, b, c) -> a + b + c;
        Calculator formula = (a, b, c) -> a * b - c;

        System.out.println(add.calculate(2, 3, 4) + " " + formula.calculate(2, 3, 4));

        // 3. Built-in functional interfaces
        Predicate<Integer> isEven = n -> n % 2 == 0;       // T -> boolean
        Function<String, Integer> len = s -> s.length();   // T -> R
        Consumer<String> print = s -> System.out.println(s); // T -> nothing
        Supplier<String> hello = () -> "hi";               // nothing -> T
        System.out.println(isEven.test(4) + " " + len.apply("Java"));
        print.accept(hello.get());

        // 4. Method reference = shorter lambda that just calls one method
        Consumer<String> print2 = System.out::println;
        print2.accept("method reference");
    }
}
