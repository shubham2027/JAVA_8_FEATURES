public class Exception {
    public static void main(String[] args) {
        try {
            int result = 10 / 2;
            System.out.println("Result: " + result);
            int[] numbers = {1, 2, 3};
            System.out.println("Accessing element: " + numbers[5]);
        } catch (ArithmeticException e) {
            System.out.println(e); // prehandled exception in java
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println( e);
        }
    }
}
