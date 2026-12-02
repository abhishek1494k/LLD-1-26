# Contest 1: Coding Questions

Each question below has the full problem statement first, then every requirement listed one by one with how we solved it.

---

## Q1. Cloud Storage Billing & File Management

### The question

You are building the core backend for a cloud storage provider (like Google Drive or Dropbox). Users upload different kinds of files: documents, media (photos/video) and archives. Each file type is billed at a different rate per megabyte. The system must track all uploaded files, compute storage bills dynamically using polymorphism, and allow files to be archived (moved to cold storage) or restored. Calculating the wrong storage cost or allowing a negative file size must never happen.

**Task 1: Core file models and inheritance.** Complete `StorageItem` and its subclasses (`DocumentFile`, `MediaFile`, `ArchiveFile`).

**Task 2: Business logic and streams.** Implement `StorageService`.

### What was asked → what we did

Code is in `src/cloudstorage/`.

| # | Asked | What we did |
|---|---|---|
| 1 | Unique `fileId` from a static counter: `"F-1"`, `"F-2"`, … | `private static int counter` in `StorageItem`; constructor does `"F-" + (++counter)` |
| 2 | Throw `InvalidFileSizeException` if size is negative, in the constructor **and** the setter | One `validateSize()` method called from both the constructor and `setSizeInMb()` |
| 3 | Rates: 0.10 documents, 0.25 media, 0.05 archives | `abstract getRatePerMb()` in the parent; each subclass overrides it with its rate |
| 4 | `calculateStorageCost()` in the parent using polymorphism | `return sizeInMb * getRatePerMb();`, where Java calls the subclass's rate at runtime |
| 5 | Equality only by `fileId` | `equals()` and `hashCode()` use only `fileId` |
| 6 | Add uploaded files to an internal map | `Map<String, StorageItem> files`; `uploadFile()` does `files.put(id, item)` |
| 7 | Streams: return only active files | `filter(StorageItem::isActive).toList()` |
| 8 | Streams: sum of costs of active files | `filter(isActive).mapToDouble(calculateStorageCost).sum()` |
| 9 | Streams: most expensive active file, else throw `FileNotFoundInStorageException` | `max(Comparator.comparingDouble(...)).orElseThrow(...)` |
| 10 | Archive by ID (mark inactive), else throw `FileNotFoundInStorageException` | `files.get(id)`; if null, throw; otherwise `setActive(false)` |
| 11 | Streams: count active files of a class type | `filter(type::isInstance).count()` |
| 12 | Generic `getActiveFilesByType(Class<T> type)` that safely filters and casts | `<T extends StorageItem> List<T>` using `filter(type::isInstance).map(type::cast)` |

**Output of `cloudstorage.Main`:** the bill is 80.0, and 30.0 after the video is archived. A negative size and a missing ID both throw the right exception.

---

## Q2. Concurrent Payment Batch Processor

### The question

You are building the backend for a payment platform (like Razorpay or Stripe). Merchants submit large batches of transactions that are processed in parallel by splitting the work across worker threads. Each transaction is validated and settled independently, and the system adds up the total settled amount once all workers finish. Two threads updating the shared total at the same time must never corrupt it, and the system must never open more connections to the bank gateway than it allows.

**Task 1:** `Transaction` model and generic `Batch<T>`.
**Task 2:** Thread-safe `SettlementAccumulator`.
**Task 3:** `BankGateway` with a `Semaphore`.
**Task 4:** `PaymentBatchProcessor` with Executors + Callable + Future.
**Task 5:** `PaymentController` (provided by Scaler, no changes needed).

### What was asked → what we did

Code is in `src/payment/`.

| # | Asked | What we did |
|---|---|---|
| 1 | Immutable `transactionId` from a static counter: `"T-1"`, `"T-2"`, … | `AtomicInteger counter` (thread-safe); `"T-" + counter.incrementAndGet()` |
| 2 | `amount` and `status` (PENDING / SETTLED / FAILED) | `enum TransactionStatus`; new transactions start as PENDING |
| 3 | Throw unchecked `InvalidTransactionException` for a negative amount | Exception `extends RuntimeException`; checked in the constructor |
| 4 | Immutable: all fields final, no setters, class final | `public final class Transaction` with only `final` fields and getters |
| 5 | Settling returns a **new** settled copy and never mutates the original | `settle()` returns `new Transaction(sameId, amount, SETTLED)` via a private constructor |
| 6 | Equality only by `transactionId` | `equals()` and `hashCode()` use only the id |
| 7 | `Batch<T>` with `size()`, `getItems()` and `getChunks(n)` (roughly equal parts) | Generic class; `getChunks` gives the first `n % size` chunks one extra item (10 items into 3 → 4, 3, 3) |
| 8 | `addSettledAmount()` is thread-safe and no update is lost | `ReentrantLock`: lock, add to the total, increment the count, unlock in `finally` |
| 9 | `getTotalSettled()` and `getSettledCount()` return consistent values | Both getters also read under the lock |
| 10 | `settle(txn)`: acquire a permit (block if at the limit), sleep, return a settled copy | `permits.acquire()`, then `Thread.sleep(10)`, then `return txn.settle()` |
| 11 | Always release the permit in `finally` | `finally { permits.release(); }` |
| 12 | Throw a checked `GatewayException` if interrupted | `catch (InterruptedException e)` → `throw new GatewayException(...)` |
| 13 | Fixed pool of `availableProcessors()` threads | `Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors())` |
| 14 | One chunk per worker, each wrapped in a `Callable<Double>` that settles every transaction, adds to the accumulator and returns its subtotal | A loop builds one lambda Callable per chunk |
| 15 | Submit all tasks first, then collect with `Future.get()` | Two separate loops: one to submit, one to call `get()` |
| 16 | try-catch-finally around collection; `shutdown()` in `finally` | Catches `InterruptedException` and `ExecutionException`; `finally { executor.shutdown(); }` |
| 17 | Return a `SettlementReport` (total, count, `Optional` highest transaction via streams) | `record SettlementReport(...)`; `settled.stream().max(...)` |
| 18 | `aggregateSubtotals(List<? extends Number>)` using streams | `mapToDouble(Number::doubleValue).sum()` |

**Output of `payment.Main`:** 100 transactions give a total of 5050.0 and a count of 100, so no updates were lost. Peak connections were 3 with a limit of 3, so the semaphore held.

---

## MCQs

See [MCQ Questions.md](MCQ%20Questions.md) and [MCQ Answers.md](MCQ%20Answers.md).
