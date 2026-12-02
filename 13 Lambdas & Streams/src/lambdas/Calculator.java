package lambdas;

// Functional interface = exactly ONE abstract method -> can be written as a lambda
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b, int c);   // "anyone who is a Calculator can calculate 3 ints"
}
