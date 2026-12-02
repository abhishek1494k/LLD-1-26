# Contest 1: MCQ Answers

Questions with code are in [MCQ Questions.md](MCQ%20Questions.md). ❌ marks the ones you got wrong in the contest.

**Q1. B**: HLD is which components exist and how they connect. LLD is how the code inside each component is designed.

**Q2. C (`101`)** ❌: `count` is static, so there is only ONE shared copy. Creating a and b makes it 2, `b.count = 100` changes that shared copy, and creating c makes it 101. `a.count` reads the same variable.

**Q3. C (compile error)** ❌: `Car()` secretly starts with `super();`, but `Vehicle` only has `Vehicle(String)`. Fix: `Car() { super("C1"); ... }`.

**Q4. C**: Java allows only one parent class, and Razorpay already extends HttpClient, so use an interface. TripService depends on `PaymentGateway`, not on a concrete class.

**Q5. D**: all 5 numbers print, but the thread scheduler decides the order.

**Q6. B**: pool threads stay alive waiting for more work. `shutdown()` lets them finish and exit.

**Q7. A**: the semaphore controls HOW MANY can go in (empty/filled slots). The lock makes sure only one thread changes the list at a time.

**Q8. B (`check1 check2` then `2`)** ❌: streams are lazy and process one element at a time. `findFirst` stops at the first match, which is 2.

**Q9. A (compile error)** ❌: a lambda can only use local variables that are final or effectively final, and `total += n` changes it. Use `nums.stream().mapToInt(Integer::intValue).sum()` instead.

**Q10. D (`List<? extends Animal>`)** ❌: `? extends Animal` accepts Animal or any subtype, and reading from it is safe. Remember PECS: Producer Extends, Consumer Super.

The two coding problems are solved in `src/` (`cloudstorage` and `payment`). The runnable version of these MCQs is `src/mcq/McqAnswers.java`.
