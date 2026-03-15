import java.util.Comparator;
import java.util.List;
public class Reverse {
    public static void main(String[] args) {
        List<Integer> list = List.of(10, 23, 45, 66, 78, 91, 34, 57);
        
        List<Integer> reverse = list.stream().sorted(Comparator.naturalOrder()).toList();
        List<Integer> reverseSorted = list.stream().sorted(Comparator.reverseOrder()).toList();

        System.out.println("Natural Order Sorted List: " + reverse);
        System.out.println("Reversed Sorted List: " + reverseSorted);
    }
}
