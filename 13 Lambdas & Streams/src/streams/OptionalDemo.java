package streams;

import java.util.*;

// findFirst returns Optional: the result may not exist
public class OptionalDemo {
    // Biggest even square: evens -> square -> distinct -> descending -> first
    static Optional<Integer> biggestEvenSquare(List<Integer> list) {
        return list.stream().filter(x -> x % 2 == 0).map(x -> x * x)
                .distinct().sorted((a, b) -> b - a).findFirst();
    }

    // Without Optional: null means "not found" and nothing forces you to check
    static Integer firstEvenOrNull(List<Integer> list) {
        for (Integer x : list) if (x % 2 == 0) return x;
        return null;
    }

    public static void main(String[] args) {
        Optional<Integer> r = biggestEvenSquare(List.of(3, 2, 1, 5, 4));
        Optional<Integer> none = biggestEvenSquare(List.of(1, 3, 5));
        System.out.println(r + " " + none);          // Optional[16] Optional.empty

        if (none.isEmpty()) System.out.println("Integer not available");
        System.out.println(none.orElse(0));          // default value
        r.ifPresent(v -> System.out.println(v));     // runs only if present

        Integer n = firstEvenOrNull(List.of(1, 3, 5));
        System.out.println(n != null ? n * 2 : "null: must check manually");
    }
}
