import java.util.*;
import java.util.List;
import java.util.stream.Collectors;


public class MinMax {
    public static void main(String[] args) {
        List<Integer> list = List.of(10, 23, 45, 66, 78, 91, 34, 57);

        int min = list.stream().min(Comparator.naturalOrder()).get();
        int max = list.stream().max(Comparator.naturalOrder()).get();

        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);

    }    
}
