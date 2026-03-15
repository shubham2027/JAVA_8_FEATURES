import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Map;

public class Frequency {
    public static void main(String[] args) {
        // input of each character in a string
        String input = "streamfrequency";
        Map<Character, Long> frequencyMap = input.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Character Frequency: " + frequencyMap);
        
    }
}
