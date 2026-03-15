import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;

public class example1 {
    public static void main(String[] args) {
        List<String> names = List.of("John", "Jane", "Jack", "Jill", "Hecker", "Max");
        
        // WITHOUT STREAM API
        List<String> filterednames1 = new ArrayList<>();
        for (String name : names) {
            if (name.startsWith("J")) {
                filterednames1.add(name);
            }
        }

        // WITH STREAM API
        List<String> filterednames2 = names.stream().filter(name -> name.startsWith("J")).collect(Collectors.toList());
        
        System.out.println(filterednames1); // [John, Jane, Jack, Jill]
        System.out.println(filterednames2); // [John, Jane, Jack, Jill]
    }    
}
