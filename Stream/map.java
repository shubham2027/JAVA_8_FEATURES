import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class map {
    public static void main(String[] args) {
        List<String> names = List.of("John", "Jack", "Jill", "Hecker", "Max");
        
        // USING MAP TO CONVERT NAMES TO UPPERCASE
        List<String> uppercasedNames = names.stream().map(name -> name.toUpperCase()).toList();
        // .map(String::toUpperCase) // this also works
        // we can use either of the two map methods shown above
        
        // without stream API
        
        List<String> uppercasedNames2 = new ArrayList<>();
        for(String name : names) {
            uppercasedNames2.add(name.toLowerCase());
        }
        

        System.out.println(uppercasedNames); // [JOHN, JANE, JACK, JILL, HECKER, MAX]
        System.out.println(uppercasedNames2); // [john, jane, jack, jill, hecker, max]
    }
}
