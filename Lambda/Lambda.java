public class Lambda {

    @FunctionalInterface // Defining a functional interface
    interface Operate {
        abstract int operation(int a, int b);
    }

    public static int add(int a, int b){
        return a + b;
    }

    public static void main(String[] args) {
        Operate s = (a, b) -> a * b ; // Lambda expression for multiplication
        Operate s1 = (a, b) -> a + b ; // Lambda expression for addition

        int first = 5;
        int second = 6;
        
        int multiplication = s.operation(first, second);
        int sum = s1.operation(first, second);

        System.out.println("Multiplication of the numbers: " + multiplication); // Output: Multiplication of the numbers: 30
        System.out.println("Sum of the numbers: " + sum); // Output: Sum of the numbers: 11
        System.out.println("Using method for addition of two numbers: " + add(first, second)); // Using method reference for addition
    
        
    }
}
