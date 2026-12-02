package mcq;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 * Contest 1 - MCQ answers (Q3 to Q12). Runnable ones are shown in main().
 *
 * Q3  HLD vs LLD -> HLD = which components exist and how they connect;
 *                   LLD = how the code INSIDE each component is designed.
 *
 * Q4  Static field -> prints 101.  (your answer was wrong)
 *     count is static = ONE shared variable. a, b -> 2; b.count = 100 sets the shared one;
 *     c -> 101. a.count reads the same shared variable.
 *
 * Q5  Car extends Vehicle -> COMPILE ERROR.  (your answer was wrong)
 *     Car() secretly starts with super(); but Vehicle only has Vehicle(String).
 *     Fix: Car() { super("C1"); ... }
 *
 * Q6  Payment providers -> define a PaymentGateway interface; both implement it;
 *     TripService depends on the interface. (Razorpay already extends HttpClient,
 *     so it can't extend another class - Java has single inheritance.)
 *
 * Q7  5 threads -> all of 1..5 print, order NOT guaranteed.
 *
 * Q8  Program never ends -> call pool.shutdown(). Pool threads are alive and waiting.
 *
 * Q9  Semaphore = counts capacity (how many can go in); mutex/lock = protects the
 *     actual change to shared data.
 *
 * Q10 Lazy findFirst -> "check1 check2" then 2.  (your answer was wrong)
 *     Streams process one element at a time and findFirst stops at the first match.
 *
 * Q11 total += n inside lambda -> COMPILE ERROR.  (your answer was wrong)
 *     Lambdas can only use local variables that are final / effectively final.
 *
 * Q12 Read-only list of Cat/Mammal/Animal -> void print(List<? extends Animal> list)
 *     (your answer was wrong). "extends" = read (Producer Extends from PECS).
 */
public class McqAnswers {

    // ---------- Q4 ----------
    static class Test {
        static int count = 0;
        Test() { count++; }
    }

    // ---------- Q5 (fixed version that compiles) ----------
    static class Vehicle { Vehicle(String id) { System.out.println("Vehicle: " + id); } }
    static class Car extends Vehicle {
        Car() { super("C1"); System.out.println("Car created"); }   // without super("C1") -> compile error
    }

    // ---------- Q6 ----------
    interface PaymentGateway { void pay(double amount); }
    static class RazorpayClient implements PaymentGateway { public void pay(double a) { System.out.println("Razorpay paid " + a); } }
    static class PaytmClient implements PaymentGateway { public void pay(double a) { System.out.println("Paytm paid " + a); } }
    static class TripService {
        private final PaymentGateway gateway;           // depends on the interface only
        TripService(PaymentGateway gateway) { this.gateway = gateway; }
        void book(double amount) { gateway.pay(amount); }
    }

    // ---------- Q12 ----------
    static class Animal { public String toString() { return getClass().getSimpleName(); } }
    static class Mammal extends Animal { }
    static class Cat extends Mammal { }
    static void print(List<? extends Animal> list) {
        for (Animal a : list) System.out.print(a + " ");   // reading is safe
        System.out.println();
    }

    public static void main(String[] args) throws Exception {
        System.out.println("--- Q4 ---");
        Test a = new Test(); Test b = new Test();
        b.count = 100;              // IntelliJ warns: static accessed via instance
        Test c = new Test();
        System.out.println(a.count);   // 101

        System.out.println("--- Q5 ---");
        new Car();

        System.out.println("--- Q6 ---");
        new TripService(new RazorpayClient()).book(500);
        new TripService(new PaytmClient()).book(300);

        System.out.println("--- Q7 ---");
        for (int i = 1; i <= 5; i++) {
            int n = i;
            Thread t = new Thread(() -> System.out.print(n + " "));
            t.start();
            t.join();   // join only to keep output tidy here; without it order is random
        }
        System.out.println();

        System.out.println("--- Q8 ---");
        ExecutorService pool = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 5; i++) { int id = i; pool.execute(() -> System.out.print("task" + id + " ")); }
        pool.shutdown();            // remove this and the program never exits
        pool.awaitTermination(1, java.util.concurrent.TimeUnit.SECONDS);
        System.out.println();

        System.out.println("--- Q10 ---");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);
        Optional<Integer> result = nums.stream()
                .filter(n -> { System.out.print("check" + n + " "); return n % 2 == 0; })
                .findFirst();
        System.out.println("\n" + result.get());

        System.out.println("--- Q11 ---");
        // int total = 0; nums.forEach(n -> total += n);   // COMPILE ERROR
        int total = nums.stream().mapToInt(Integer::intValue).sum();   // correct way
        System.out.println(total);

        System.out.println("--- Q12 ---");
        print(List.of(new Cat(), new Cat()));
        print(List.of(new Mammal()));
        print(List.of(new Animal()));
    }
}
