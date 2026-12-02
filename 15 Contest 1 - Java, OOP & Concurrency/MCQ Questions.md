# Contest 1: MCQ Questions

These are the real questions from Scaler's Contest 1 (Java, OOP and Concurrency). Try each one first. The answers are in [MCQ Answers.md](MCQ%20Answers.md).

---

## Q1. System Design Scope Levels

Which statement best captures the difference between HLD and LLD?

- A) HLD writes the actual code; LLD designs the database schema
- B) HLD defines what components exist and how they connect; LLD focuses on how the code inside each component is designed and written
- C) HLD is only for FAANG interviews; LLD is only for startups
- D) HLD and LLD are the same thing at different companies

---

## Q2. Static Field Instance Access

```java
public class Test {
    static int count = 0;
    Test() { count++; }

    public static void main(String[] args) {
        Test a = new Test();
        Test b = new Test();
        b.count = 100;
        Test c = new Test();
        System.out.println(a.count);
    }
}
```

What is the output?

- A) `1`
- B) `3`
- C) `101`
- D) `100`

---

## Q3. Determining Output

```java
class Vehicle {
    Vehicle(String id) { System.out.println("Vehicle: " + id); }
}

class Car extends Vehicle {
    Car() { System.out.println("Car created"); }
}
```

What happens when you compile this code?

- A) It compiles; creating a `Car` prints "Car created" only
- B) It compiles; creating a `Car` prints both lines
- C) Compile error: Car's constructor has no matching `super()` call and Vehicle has no no-arg constructor
- D) Runtime exception when `Car` is instantiated

---

## Q4. Multiple Vendor Interface Design

You have `RazorpayClient` (from a third-party SDK that already extends `HttpClient`) and `PaytmClient`. You want `TripService` to work with any payment provider without knowing the concrete type. What is the correct design?

```java
class RazorpayClient extends HttpClient { ... }   // from an SDK, can't change its parent
class PaytmClient { ... }

class TripService {
    // should work with Razorpay OR Paytm
}
```

- A) Make both extend a common abstract class `AbstractPaymentGateway`
- B) Make `TripService` hold an `Object` and cast as needed
- C) Define a `PaymentGateway` interface with `pay()`; both implement it; `TripService` depends on the interface
- D) Use inheritance so `TripService extends RazorpayClient`

---

## Q5. Thread Execution Order

```java
class Printer implements Runnable {
    private int n;
    Printer(int n) { this.n = n; }
    public void run() { System.out.print(n + " "); }
}

public class Main {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            new Thread(new Printer(i)).start();
        }
    }
}
```

Which statement about the output is correct?

- A) It always prints `1 2 3 4 5`
- B) It always prints `5 4 3 2 1`
- C) It throws a race condition exception
- D) The numbers 1–5 will all be printed, but the order is not guaranteed

---

## Q6. Executor Pool

```java
ExecutorService pool = Executors.newFixedThreadPool(3);
for (int i = 1; i <= 5; i++) {
    pool.execute(new SomeTask(i));
}
// all tasks print correctly here
```

All tasks run and print their output, yet the program never terminates. What is the fix?

- A) Increase the pool size to 5
- B) Call `pool.shutdown()` after submitting the tasks
- C) Use `submit()` instead of `execute()`
- D) Replace `FixedThreadPool` with `CachedThreadPool`

---

## Q7. Semaphore Vs Mutex Roles

In a producer-consumer setup that uses both a counting semaphore and a mutex/lock, which statement correctly distinguishes the roles of the two?

```java
Semaphore producerSema = new Semaphore(maxSize);   // empty slots
Semaphore consumerSema = new Semaphore(0);         // filled slots
Lock lock = new ReentrantLock();                   // protects the list

// producer
producerSema.acquire();
lock.lock();
try { list.add(item); } finally { lock.unlock(); }
consumerSema.release();
```

- A) The semaphore counts how many threads may enter (capacity/availability); the mutex protects the actual mutation of shared data
- B) The semaphore protects the ArrayList mutation; the mutex counts capacity
- C) Both do exactly the same job, so only one is needed
- D) The mutex allows N threads in; the semaphore allows only 1

---

## Q8. Lazy Stream Short-Circuit

```java
List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6);
Optional<Integer> result = nums.stream()
        .filter(n -> {
            System.out.print("check" + n + " ");
            return n % 2 == 0;
        })
        .findFirst();
System.out.println("\n" + result.get());
```

What is printed?

- A) `check1 check2 check3 check4 check5 check6` then `2`
- B) `check1 check2` then `2`
- C) `check2 check4 check6` then `2`
- D) `2` only

---

## Q9. Lambda Variable Capture Rule

```java
int total = 0;
List<Integer> nums = Arrays.asList(1, 2, 3);
nums.forEach(n -> total += n);
System.out.println(total);
```

What happens?

- A) Compile error: `total` must be final or effectively final to be used in a lambda
- B) Prints `0`
- C) Prints `6`
- D) Throws `ConcurrentModificationException`

---

## Q10. Generic Wildcard List Method

Given `Cat extends Mammal extends Animal`, which method signature allows you to pass a `List<Cat>`, a `List<Mammal>`, or a `List<Animal>` for read-only iteration?

```java
class Animal { }
class Mammal extends Animal { }
class Cat extends Mammal { }

void print(/* ??? */ list) {
    for (Animal a : list) System.out.println(a);
}
```

- A) `void print(List<Animal> list)`
- B) `void print(List<? super Animal> list)`
- C) `void print(List<Object> list)`
- D) `void print(List<? extends Animal> list)`
