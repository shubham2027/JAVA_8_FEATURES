import java.util.List;
public class reduce {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        
        // USING REDUCE TO SUM THE NUMBERS
        int sum = numbers.stream().reduce(0, (a, b) -> a + b);
        // int sum = numbers.stream().reduce(0, Integer::sum);

        // .reduce(0, Integer::sum) // this also works
        // we can use either of the two reduce methods shown above
        
        // without stream API
        
        int sum2 = 0;
        for(int number : numbers) {
            sum2 += number;
        }
        
        

        System.out.println(sum); // 15
        System.out.println(sum2); // 15
    }
}
