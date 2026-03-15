import java.util.*;
import java.util.ArrayList;

public class List {
    public static void main(String[] args) {
    //    making a list and adding 5 elements and printing them
        ArrayList<String> myList = new ArrayList<>(); 
        myList.add("Apple");
        myList.add("Banana");   
        myList.add("Cherry");
        myList.add("Date");
        for(String fruit: myList){
            System.out.println(fruit);
        }
        System.out.println("Size of the list: " + myList.size());
        System.out.println("Element at index 2: " + myList.get(2));
        myList.remove("Banana");
        System.out.println("List after removing Banana: " + myList);
        
        if(myList.contains("banana")){
            System.out.println("Banana is present in the list");
        }
        else{
            System.out.println("Banana is not present in the list");
        }
        
    }
}