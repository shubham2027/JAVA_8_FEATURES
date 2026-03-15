// Comparator to sort Teachers by age in ascending order
import java.util.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import java.util.Comparator;


class AgeComparator implements Comparator<Teachers>{
    @Override
    public int compare(Teachers t1, Teachers t2) {
        if(t1.age != t2.age) {
            return t1.age - t2.age; // Ascending order based on age
        }
        return t1.name.compareTo(t2.name);
    }
}
public class Teachers {

    String name;
    int age;
    int salary;
    public Teachers(String name, int age, int salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public static void main(String[] args) {
        List<Teachers> list = new ArrayList<>();
        list.add(new Teachers("Mr. Smith", 45, 50000));
        list.add(new Teachers("Ms. Johnson", 38, 55000));
        list.add(new Teachers("Mrs. Brown", 50, 60000));

        // Sorting teachers by age in ascending order
        Collections.sort(list, new AgeComparator());

        for(Teachers t : list ){
            System.out.println(t.name + " " + t.age + " " + t.salary);
        }
    }
    
}
