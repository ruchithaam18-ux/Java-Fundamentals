import java.io.StreamCorruptedException;
import java.sql.SQLOutput;

public class Loops {
    public static void main (String [] args){
        // for loop
        System.out.println("For loop");
        for (int i =0;i<=10;i++){
            System.out.println(i);
        }
        //while loop
        System.out.println("While loop");
        int j = 0;
        while(j<=10){
            System.out.println(j);
            j++;
        }
        // do while loop
        System.out.println("Do While loop");
        int k =0;
        do{
            System.out.println(k);
            k++;
        }while(k<=10);
        // another example for do while
        int a=1;
        do{
            System.out.println("this will be printed atleast once");
            a++;
        }while(a>2);
    }
}
