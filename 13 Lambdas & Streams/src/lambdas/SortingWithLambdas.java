package lambdas;

import java.util.*;

// Sort by square: compare returns negative -> a first, positive -> b first
public class SortingWithLambdas {
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(2, 4, -3, -5, 1);

        // Old way: a whole Comparator class (anonymous here)
        l.sort(new Comparator<Integer>() {
            public int compare(Integer a, Integer b) { return Integer.compare(a * a, b * b); }
        });

        // Lambda way: same rule, one line
        l.sort((a, b) -> Integer.compare(a * a, b * b));
        System.out.println(l);   // [1, 2, -3, 4, -5]
    }
}
