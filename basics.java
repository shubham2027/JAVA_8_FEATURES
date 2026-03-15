// Basics of Java

import java.util.*;

public class basics{
    
    // Function to print age
    public static void printAge(int age){
        System.out.println("Your age is: " + age);
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Name: ");

        String name = sc.nextLine();
        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Hello " + name + "!");
        printAge(age);

        // If-else condition
        if(age < 18){
            System.out.println("You are a minor.");
        } else {
            System.out.println("You are an adult.");
        }

        // Switch case
        switch(age){
            case 1:
                System.out.println("ONE");
                break;
            case 2:
                System.out.println("TWO");
                break;
            case 3:
                System.out.println("THREE");    
                break;
            case 23:
                System.out.println("TWENTY THREE");
                break;  
            default:
                System.out.println("AGE NOT FOUND");
        }
    }
}

