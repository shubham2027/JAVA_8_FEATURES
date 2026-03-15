import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;   
class OddEven{
    public static void main(String[] args) {
        List<Integer> list = List.of(10, 23, 45, 66, 78, 91, 34, 57);
        List<Integer> odd = list.stream().filter(item -> item % 2 != 0).toList();


        list.stream().filter(item -> item % 2 != 0).forEach(System.out::println);
        
        Map<Boolean, List<Integer>> map = list.stream().collect(Collectors.partitioningBy(item -> item % 2 == 0)); // separates even and odd like this: {true=[10, 66, 78, 34], false=[23, 45, 91, 57]}

        System.out.println("Odd Numbers: " + odd);
        System.out.println("Odd and Even separated by using Stream separation: " + map.get(false));
    }
}