
import java.util.List;

public class FindingInteger {
    public static void main(String[] args) {
        List<Integer> list = List.of(10, 23, 45, 5, 78, 91, 5, 57);

        List<Integer> onlyFive = list.stream().filter(i -> i%5 == 0).toList();

        
        System.out.println(onlyFive);
        
    }    
}
