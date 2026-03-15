import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import javax.print.DocFlavor.INPUT_STREAM;

public class RemoveDuplicate {
    public static void main(String[] args) {
        List<Integer> list = List.of(10, 10, 10, 10, 23, 45, 10, 66, 78, 23, 91, 34, 57, 45);
        
        List<Integer> distinctList = list.stream().distinct().toList();

        List<Integer> uniquList = new ArrayList<>();

        for(int i: list){
            if(!uniquList.contains(i)){
                uniquList.add(i);
            }
        }
        System.out.println("Printing unique integers without using java 8 feature: "+uniquList);
        
    

        
        System.out.println("List after removing duplicates using java 8 feature: " + distinctList);
    }
}
