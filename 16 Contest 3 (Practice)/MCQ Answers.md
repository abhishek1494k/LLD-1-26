# Contest 3: MCQ Answers

Questions with code are in [MCQ Questions.md](MCQ%20Questions.md).

**Q1. C (`99 1`)**: `arr` is a copy of the reference, but it points to the same array, so `arr[0] = 99` is visible outside. `x` is a copy of the int, so changing it does nothing outside.

**Q2. B**: `final` fields can't be reassigned, having no setters means nothing changes them, and a `final` class can't be subclassed into a mutable one. If a field holds a mutable object (like a List), also make defensive copies.

**Q3. D (compile error)**: a normal (concrete) class must implement every abstract method it inherits, or be declared `abstract` itself.

**Q4. C (unpredictable)**: `count++` is really read, add and write. The two threads overwrite each other's updates, so some are lost. Fix it with `synchronized` or `AtomicInteger`.

**Q5. B**: `submit()` returns straight away, so "submitted" prints first. `get()` then blocks until the task finishes (about 1 second) and prints 42.

**Q6. B (`30`)**: the squares are 1 + 4 + 9 + 16 = 30.

**Q7. D**: a stream can be used only once. The second terminal operation throws `IllegalStateException`. Create a new stream instead.

**Q8. B**: the bound `T extends Item` tells the compiler that every `T` is an `Item`, so calling `getPrice()` is safe.
