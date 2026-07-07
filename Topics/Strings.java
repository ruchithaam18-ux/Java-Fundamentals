import java.util.*;
public class Strings {
    public static void main (String [] args){
        // String is a non primitive data type
        // string declaration
        String name = "Tony";
        String fullName = "Tony Stark"; // space is also a character in java
        String sentence = "My name is Tony Stark.";
        // or
        Scanner sc = new Scanner (System.in);
        //String n = sc.next();
        String n = sc.nextLine();
        System.out.println("Your name is: "+n);
    }
}
