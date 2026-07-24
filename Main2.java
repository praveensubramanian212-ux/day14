package Day14;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main2 {
    public static void main(String[] args) {

        String[] words = {
                "java", "python", "java", "c", "python", "java"
        };

        Map<String, Long> count = Arrays.stream(words)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));

        System.out.println(count);
    }
}
