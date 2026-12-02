# Contest 3: Coding Questions

Each question below has the problem statement first, then every requirement listed one by one with how we solved it.

---

## Q1. Library Items and Fine Service

### The question

A library lends out books, magazines and DVDs. Each item that comes back late is fined per overdue day, and the rate depends on the item type. Build the item models using inheritance, and a `FineService` that tracks borrowed items and calculates outstanding fines using Java Streams.

**Part A: core models and inheritance.** Complete `LibraryItem` and its subclasses `BookItem`, `MagazineItem` and `DvdItem`.

**Part B: fine service.** Complete `FineService` using an in-memory map keyed by item ID, with Java Streams for filtering and adding up. Raw loops are not allowed for filtering or aggregating.

### What was asked → what we did

Code is in `src/library/`.

| # | Asked | What we did |
|---|---|---|
| 1 | Unique IDs from a shared static counter: `L-1`, `L-2`, … | `private static int itemCounter` in `LibraryItem`; a `synchronized nextItemNumber()` gives `"L-" + (++itemCounter)` |
| 2 | Reject negative overdue days with `InvalidOverdueDaysException`, in the constructor **and** the setter | One `validateOverdueDays()` method called from both the constructor and `setOverdueDays()` |
| 3 | Fine rates: 2.0 per day for books, 1.0 for magazines, 5.0 for DVDs | `abstract getFinePerDay()` in the parent; each subclass returns its own rate |
| 4 | Calculate the fine polymorphically in the parent: `overdueDays * getFinePerDay()` | `calculateFine()` in `LibraryItem`; Java calls the right subclass rate at runtime |
| 5 | Track whether an item is returned; new items start as not returned | `boolean returned = false`; `markReturned()` comes from the `Returnable` interface |
| 6 | `equals()` and `hashCode()` use only `itemId` | Both compare and hash only `itemId` (declared `final` so subclasses can't break it) |
| 7 | Add an item to the map | `Map<String, LibraryItem> items`; `addItem()` does `items.put(id, item)` |
| 8 | Return only items that have not been returned | `filter(item -> !item.isReturned()).collect(toList())` |
| 9 | Sum the outstanding fines of not-returned items | `filter(!returned).mapToDouble(LibraryItem::calculateFine).sum()` |
| 10 | Mark an item returned by ID; throw `ItemNotFoundException` if it doesn't exist | `items.get(id)`; if null, throw; otherwise `item.markReturned()` |
| 11 | Count not-returned items of a given `Class<? extends LibraryItem>` using `type.isInstance(item)` | `filter(!returned).filter(type::isInstance).count()` |
| 12 | No raw loops in `FineService` | Every method uses a stream; there is no `for` loop |

**Output of `library.Main`:** Book (3 days) costs 6, Magazine (4 days) costs 4 and DVD (2 days) costs 10, for a total of **20.0**. After the DVD is returned the total is **10.0**. A negative number of days and a missing ID both throw the right exception.

---

## Q2. Poll Voting and Concurrent Tally

### The question

An online poll receives many votes that must be counted quickly by splitting the work across threads. The count must never lose a vote, even when many threads add to it at the same time, and only a limited number of workers may process votes at once.

**Part A:** immutable `Vote` and generic `BallotBox<T>`.
**Part B:** thread-safe `VoteTally` and a `WorkerLimiter` that uses a `Semaphore`.
**Part C:** `PollService` that counts all votes in parallel with a thread pool.

### What was asked → what we did

Code is in `src/poll/`.

| # | Asked | What we did |
|---|---|---|
| 1 | Immutable `Vote` with a unique ID: `V-1`, `V-2`, … | `public final class Vote` with `final` fields; a `synchronized` counter builds `"V-" + n` |
| 2 | Candidate must not be null or blank | Constructor throws `InvalidVoteException` if `candidate == null \|\| candidate.isBlank()` |
| 3 | Getters, plus equality and hash code based only on `voteId` | Getters only (no setters); `equals()` and `hashCode()` use `voteId` |
| 4 | Generic `BallotBox<T>` that stores a list and exposes its size and items | `class BallotBox<T>` with `size()` and `getItems()` |
| 5 | Split the items into roughly equal sublists without losing any | `split(parts)`: each part gets `size / parts` items, and the first `size % parts` parts get one extra (10 into 3 → 4, 3, 3) |
| 6 | `VoteTally.countOne()` must never lose increments under concurrency, and reads must be safe | `synchronized countOne()` and `synchronized getTotalVotes()` |
| 7 | `WorkerLimiter` uses a `Semaphore`: acquire a permit, `Thread.sleep(50)`, return the candidate | `semaphore.acquire()`, then `Thread.sleep(50)`, then `return vote.getCandidate()` |
| 8 | Turn an interruption into `TallyException` | `catch (InterruptedException e)` → `throw new TallyException(...)` (a checked exception) |
| 9 | Always release a permit that was acquired | `finally { semaphore.release(); }`, reached only after a successful `acquire()` |
| 10 | Get the processor count and create a fixed pool of that size | `Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors())` |
| 11 | Split the ballot box into that many chunks | `box.split(cores)` |
| 12 | Create and submit one `Callable<Integer>` per chunk **before** collecting results | The first loop only submits and stores each `Future` |
| 13 | For each vote call `limiter.process(vote)`, then `tally.countOne()`, handling `TallyException` | Inside the Callable: try `process()`, then `countOne()`; a `TallyException` is wrapped and rethrown |
| 14 | Collect the futures, handle interruption and execution failures, and always shut down the pool | The second loop calls `future.get()`; catches `InterruptedException` and `ExecutionException`; `finally { pool.shutdown(); }` |
| 15 | Return `tally.getTotalVotes()` | Last line of `tallyAll()` |
| 16 | `sumCounts(List<? extends Number>)` with a stream that converts to int and sums | `counts.stream().mapToInt(Number::intValue).sum()` |

**Output of `poll.Main`:** 100 votes are counted as **100**, so none were lost. It takes about 0.5 s because at most 10 workers run at a time, each sleeping 50 ms. `sumCounts([10, 20.5, 30])` returns **60**.

---

## MCQs

See [MCQ Questions.md](MCQ%20Questions.md) and [MCQ Answers.md](MCQ%20Answers.md).
