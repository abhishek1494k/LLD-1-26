package mcq;

import java.util.List;
import java.util.Scanner;

/** A repeatable console quiz for practicing the Java MCQs. */
public final class PracticeQuiz {
    private record Question(String prompt, List<String> choices, int answer, String explanation) {}

    private static final List<Question> QUESTIONS = List.of(
        new Question("Pass-by-value reference semantics: what is printed?",
            List.of("1 1", "99 99", "99 1", "1 99"), 3,
            "The array contents can be changed through the copied reference; assigning to the primitive parameter does not change the caller's variable."),
        new Question("Which combination best supports an immutable class?",
            List.of("Private fields and getters only", "All fields final, no setters, and class final", "Static fields with validated setters", "A copy constructor and equals()"), 2,
            "Final fields and no mutators prevent reassignment; a final class prevents subclasses from adding mutable behavior. Mutable field values also need defensive copies."),
        new Question("A concrete subclass does not implement an inherited abstract method. What happens?",
            List.of("It compiles and returns 0", "A runtime exception occurs when called", "Abstract methods are optional", "Compilation fails unless the subclass is abstract"), 4,
            "A concrete subclass must implement inherited abstract methods or be declared abstract itself."),
        new Question("Two threads concurrently increment and decrement a plain int without synchronization. What is the final value?",
            List.of("Always 0", "Always a large positive number", "Unpredictable, often non-zero", "Always an exception"), 3,
            "Read-modify-write operations can race and overwrite one another, so updates can be lost."),
        new Question("A task is submitted to an ExecutorService, then get() is called on its Future. What is the behavior?",
            List.of("Prints 42, then submitted", "Prints submitted, waits for the task, then prints 42", "Prints both at the same time", "Throws because Callable returns a value"), 2,
            "submit() starts work asynchronously. Future.get() blocks until the result is available."),
        new Question("What is the sum of squares of 1, 2, 3, and 4 in a stream?",
            List.of("10", "30", "100", "24"), 2,
            "1² + 2² + 3² + 4² = 1 + 4 + 9 + 16 = 30."),
        new Question("What happens when the same Java Stream is consumed twice?",
            List.of("It prints the sequence twice", "Compilation fails", "The second operation does nothing", "It prints once, then throws IllegalStateException"), 4,
            "A stream can be consumed only once; attempting another terminal operation on it throws IllegalStateException."),
        new Question("Why use T extends Item as a generic bound?",
            List.of("It allows any object type", "It guarantees T is an Item or subtype, so Item methods are safe to call", "It makes the class thread-safe", "It is only stylistic"), 2,
            "The upper bound lets the compiler guarantee that values of T support Item's methods.")
    );

    private PracticeQuiz() {}

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean retry;
            do {
                runAttempt(scanner);
                System.out.print("\nTake another attempt? (y/n): ");
                retry = scanner.nextLine().trim().equalsIgnoreCase("y");
            } while (retry);
            System.out.println("Good work. You can run the practice test again any time.");
        }
    }

    private static void runAttempt(Scanner scanner) {
        int[] answers = new int[QUESTIONS.size()];
        System.out.println("\nJava Practice Test — " + QUESTIONS.size() + " questions");
        System.out.println("Answers and explanations appear after you finish.\n");

        for (int i = 0; i < QUESTIONS.size(); i++) {
            Question question = QUESTIONS.get(i);
            System.out.println((i + 1) + ". " + question.prompt());
            for (int c = 0; c < question.choices().size(); c++) {
                System.out.println("  " + (c + 1) + ") " + question.choices().get(c));
            }
            answers[i] = readChoice(scanner, question.choices().size());
            System.out.println();
        }

        int score = 0;
        for (int i = 0; i < QUESTIONS.size(); i++) {
            Question question = QUESTIONS.get(i);
            boolean correct = answers[i] == question.answer();
            if (correct) score++;
            System.out.printf("%d. %s — correct answer: %d) %s%n   %s%n",
                i + 1, correct ? "Correct" : "Review",
                question.answer(), question.choices().get(question.answer() - 1),
                question.explanation());
        }
        System.out.printf("%nScore: %d/%d%n", score, QUESTIONS.size());
    }

    private static int readChoice(Scanner scanner, int choiceCount) {
        while (true) {
            System.out.print("Your answer (1-" + choiceCount + "): ");
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= choiceCount) return choice;
            } catch (NumberFormatException ignored) {
                // Show the same prompt again for non-numeric input.
            }
            System.out.println("Enter a number from 1 to " + choiceCount + ".");
        }
    }
}
