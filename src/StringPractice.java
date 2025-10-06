import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringPractice {

    public StringPractice(List<Integer> intNumbers) {
        System.out.println("Integers: " + intNumbers);
    }

    public static void main(String[] args) {
        List<String> stringNumbers = Arrays.asList("2", "5", "11", "46", "23", "8");

        List<Integer> intNumbers = stringNumbers.stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        double average = intNumbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);

        List<Integer> odd = intNumbers.stream().filter(n -> n%2 !=0).collect(Collectors.toList());
        List<Integer> even = intNumbers.stream().filter(n -> n%2 ==0).collect(Collectors.toList());
        int max = intNumbers.stream().max(Integer::compareTo).orElse(Integer.MAX_VALUE);

        System.out.println("Odd numbers: " + odd);
        System.out.println("Even numbers: " + even);
        System.out.println("Max: " + max);

        // Create instance of StringPractice
        new StringPractice(intNumbers);
    }
}
