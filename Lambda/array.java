
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;
public class array {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Banana");
        list.add("Apple");
        list.add("Cherry");

        list.forEach(name -> System.out.println(name)); // using arrow function to print elements
        Collections.sort(list, (a, b) -> a.compareTo(b)); // sorting using comparable with lambda expression 
        // Collections.sort(list, (a, b) -> b.compareTo(a)); // sorting in reverse order using lambda expression
        // System.out.println("Sorted List using comparable: " + list);

        Comparator<String> comparator = (a, b) -> {
            System.out.println("Comparing " + a + " and " + b);
            return a.compareTo(b);
            // return b.compareTo(a); // for reverse order like comparing b to a
        };

        Collections.sort(list, comparator);
        System.out.println("Sorted List using comparator: " + list);
    }
}

