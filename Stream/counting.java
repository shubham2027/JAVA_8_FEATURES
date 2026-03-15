import java.util.stream.Collectors;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class counting {
    public static void main(String[] args) {
        List<String> list = List.of("apple", "banana", "cherry", "apple", "banana");
        Map<String, Long> map = list.stream().collect(Collectors.groupingBy(item-> item, Collectors.counting()));
        Map<String, Integer> map2 = new HashMap<>();

        for(String item: list){
            map2.put(item, map2.getOrDefault(item, 0)+1);
        }


        System.out.println(map); // {banana=2, cherry=1, apple=2}
        System.out.println(map2); // {banana=2, cherry=1, apple=2}
        
    }


}
