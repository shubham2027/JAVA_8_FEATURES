// package JAVA 8 FEATURES;

public class Lambda2 {
   public static void main(String[] args) {

        // new Thread(new Runnable(){
        //     @Override
        //     public void run(){
        //         System.out.println("New thread created ");
        //     }
        // }).start();
        
        
    // Using Lambda function 
        Runnable r = () -> System.out.println("New thread created ");
        r.run();
        
    } 
}
