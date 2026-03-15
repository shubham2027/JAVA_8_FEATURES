
public class demo {
    int id = 10;
    int roll = 20;
    demo(){
        id = 30;
        roll = 40;

        this.id = 500;
        this.roll = 600;

        // System.out.println("id: " + id); // output 
        // System.out.println("roll: " + roll); // output
        // System.out.println("id: " + this.id); // output
        // System.out.println("roll: " + this.roll); // output
    } 


    public void display(){
        System.out.println("Display printed!!" );
    }

    public void name(){
        this.display();
        System.out.println("Name printed!!" );
    }

    public static void main(String[] args) {
        // demo obj = new demo();
        // obj.name();

        String str1 = "Java";
        String str2 = "Java";
        String str3 = new String("Java");
        System.out.println(str1 == str2); // true
        System.out.println(str1.equals(str2)); // true
        System.out.println(str1 == str3); // false because == compare reference not value
        System.out.println(str1.equals(str3)); // true because .equals compare value not reference

    }
   
   
}


