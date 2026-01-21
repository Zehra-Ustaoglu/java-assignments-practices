package lab;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task3Streams {
    public static void main(String[] args) {
        List<String> names = Arrays.asList(
                "Eve", "AI", "alice", "Bob", "ALICE", "zoe", "Ann", "Charlie", "bob"
        );

        System.out.println("Original: " + names);

        List<String> processed = names.stream()
                .filter(s -> s.length() > 3)          // 3’ten uzun
                .map(String::toUpperCase)             // UPPERCASE
                .distinct()                           // tekrar yok
                .sorted()                             // alfabetik
                .collect(Collectors.toList());

        System.out.println("Processed: " + processed);
    }
}
