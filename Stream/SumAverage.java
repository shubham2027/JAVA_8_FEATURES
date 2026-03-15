import java.util.List;
import java.util.Arrays;

public class SumAverage {
    public static void main(String[] args) {

       int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9 ,10};
       
       int sum = Arrays.stream(arr).sum();
       Double avg = Arrays.stream(arr).average().getAsDouble();
       
       System.out.println("Sum of the Array: "+sum);
       System.out.println("Average of the Array: "+avg);
       
    }
}



