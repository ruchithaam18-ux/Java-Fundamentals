import java.util.*;
public class functionsInJava {
    public static void printMyName(String name){
        System.out.println(name);
       return;
    }
    public static void main (String [] args){
        String name;
        System.out.print("Please enter your Name: ");
        Scanner sc = new Scanner(System.in);
        name = sc.next();
        printMyName(name); // function call
    }
}
