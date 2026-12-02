# Contest 3: MCQ Questions

Try each one yourself first. The answers are in [MCQ Answers.md](MCQ%20Answers.md).

---

## Q1. Pass-by-value with references

```java
public class Main {
    static void change(int[] arr, int x) {
        arr[0] = 99;
        x = 99;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int x = 1;
        change(arr, x);
        System.out.println(arr[0] + " " + x);
    }
}
```

What is printed?

- A) `1 1`
- B) `99 99`
- C) `99 1`
- D) `1 99`

---

## Q2. Immutable class design

```java
public class Money {
    private int amount;
    private String currency;

    public Money(int amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public int getAmount() { return amount; }
    public void setAmount(int amount) { this.amount = amount; }
}
```

You want to make `Money` **immutable**. Which combination is correct?

- A) Keep fields private and just add getters
- B) Make all fields `final`, remove the setters, and declare the class `final`
- C) Make the fields `static` and validate inside the setters
- D) Add a copy constructor and override `equals()`

---

## Q3. Concrete subclass of an abstract class

```java
abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double r = 2;
    // area() is NOT implemented
}

public class Main {
    public static void main(String[] args) {
        Shape s = new Circle();
        System.out.println(s.area());
    }
}
```

What happens?

- A) It compiles and prints `0.0`
- B) It compiles, but throws an exception when `area()` is called
- C) Abstract methods are optional, so it prints nothing
- D) Compile error: `Circle` must implement `area()` or be declared `abstract`

---

## Q4. Race condition

```java
public class Main {
    static int count = 0;

    public static void main(String[] args) throws InterruptedException {
        Thread inc = new Thread(() -> { for (int i = 0; i < 100000; i++) count++; });
        Thread dec = new Thread(() -> { for (int i = 0; i < 100000; i++) count--; });
        inc.start(); dec.start();
        inc.join();  dec.join();
        System.out.println(count);
    }
}
```

What is printed?

- A) Always `0`
- B) Always a large positive number
- C) Unpredictable: often not 0, and different on each run
- D) Always throws an exception

---

## Q5. `Future.get()` blocking

```java
ExecutorService pool = Executors.newSingleThreadExecutor();

Future<Integer> f = pool.submit(() -> {
    Thread.sleep(1000);      // 1 second of work
    return 42;
});

System.out.println("submitted");
System.out.println(f.get());
pool.shutdown();
```

What is the behaviour?

- A) Prints `42`, then `submitted`
- B) Prints `submitted` immediately, waits about 1 second, then prints `42`
- C) Prints both at exactly the same time
- D) Throws, because a Callable can't return a value

---

## Q6. Stream map + reduce

```java
List<Integer> nums = List.of(1, 2, 3, 4);

int result = nums.stream()
        .map(n -> n * n)
        .reduce(0, Integer::sum);

System.out.println(result);
```

What is printed?

- A) `10`
- B) `30`
- C) `100`
- D) `24`

---

## Q7. Reusing a stream

```java
Stream<Integer> s = Stream.of(1, 2, 3);

s.forEach(n -> System.out.print(n + " "));
s.forEach(n -> System.out.print(n + " "));
```

What happens?

- A) Prints `1 2 3 1 2 3`
- B) Compile error
- C) The second `forEach` silently does nothing
- D) Prints `1 2 3` once, then throws `IllegalStateException`

---

## Q8. Bounded generic type

```java
class Item {
    double getPrice() { return 10.0; }
}

class Box<T extends Item> {
    private final T value;
    Box(T value) { this.value = value; }

    double price() {
        return value.getPrice();   // allowed?
    }
}
```

Why does `value.getPrice()` compile here?

- A) Because `T` can be any object type
- B) Because `T extends Item` guarantees `T` is an `Item` (or a subclass), so `Item` methods are safe to call
- C) Because it makes `Box` thread-safe
- D) It doesn't matter; it is only a style choice
