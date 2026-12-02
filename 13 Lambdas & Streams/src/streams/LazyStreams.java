package streams;

import java.util.*;
import java.util.stream.Stream;

// Intermediate ops only PLAN the work; the terminal op runs it
public class LazyStreams {
    public static void main(String[] args) {
        Stream<Integer> s = List.of(1, 2, 3).stream()
                .map(x -> { System.out.println("Mapping " + x); return x * x; });
        System.out.println("DONE");          // prints FIRST
        System.out.println(s.toList());       // now map runs

        // Short-circuit: stops at the first match -> only "check1 check2"
        List.of(1, 2, 3, 4).stream()
                .filter(n -> { System.out.print("check" + n + " "); return n % 2 == 0; })
                .findFirst().ifPresent(v -> System.out.println("-> " + v));
    }
}
