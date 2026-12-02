package streams;

import java.util.*;
import java.util.stream.Collectors;

public class StudentStreams {
    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("Alice", 20, 85.5), new Student("Bob", 25, 72.0),
                new Student("Charlie", 22, 91.0), new Student("Diana", 20, 64.0));

        // Toppers (marks >= 80), names only, alphabetical
        System.out.println(students.stream().filter(s -> s.marks() >= 80)
                .map(Student::name).sorted().toList());

        // Average marks
        System.out.println(students.stream().mapToDouble(Student::marks).average().orElse(0));

        // Group names by age -> {20=[Alice, Diana], 22=[Charlie], 25=[Bob]}
        System.out.println(students.stream().collect(Collectors.groupingBy(Student::age,
                Collectors.mapping(Student::name, Collectors.toList()))));

        // Highest scorer
        students.stream().max(Comparator.comparingDouble(Student::marks)).ifPresent(System.out::println);
    }
}
