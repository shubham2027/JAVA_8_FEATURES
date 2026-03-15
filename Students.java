// Comparable to sort Students by age in ascending order
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.*;

public class Students implements Comparable<Students>{
    String name;
    int age;
    int marks;

    public Students(String name, int age, int marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    @Override // it is used to override the method of parent class
    public int compareTo(Students o) {
        return this.age - o.age;  // Ascending order based on criteria provided 
    }
    
    public static void main(String[] args) {
        List<Students> list = new ArrayList<>();
        list.add(new Students("Alice", 30, 85));
        list.add(new Students("Hecker", 20, 82));
        list.add(new Students("Bob", 22, 90));
        
        // System.out.println(s1.compareTo(s2)); // Output will be negative since 85 < 90

        Collections.sort(list);
        for(Students s : list ){
            System.out.println(s.name + " " + s.age + " " + s.marks);
        }


    }
}
