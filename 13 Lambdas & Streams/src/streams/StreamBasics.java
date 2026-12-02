package streams;

import java.util.*;

// source -> intermediate ops (lazy) -> ONE terminal op. Original list never changes.
public class StreamBasics {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5, 3, 8, 1, 9, 2, 8, 6);

        System.out.println(nums.stream().filter(n -> n % 2 == 0).toList());  // [8, 2, 8, 6]
        System.out.println(nums.stream().map(n -> n * n).toList());          // squares
        System.out.println(nums.stream().distinct()
                .sorted(Comparator.reverseOrder()).limit(3).toList());       // [9, 8, 6]
        System.out.println(nums.stream().reduce(0, Integer::sum));           // 42
        System.out.println(nums.stream().filter(n -> n > 5).count());        // 4
        System.out.println(nums.stream().anyMatch(n -> n == 9));             // true
        System.out.println(nums);                                            // unchanged
    }
}
