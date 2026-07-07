import java.util.*;
public class Question_1 {
    public static void main (String [] args){
        // Linear Search
        System.out.println("Enter the number of elements in the Array");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int values[] = new int[n];
        System.out.println("Enter the numbers to be stored in the array");
        for(int i=0;i<n;i++){
            values[i] =  sc.nextInt();
        }
        // use .length
        // instead of n we can write values.length
        System.out.println("Enter the number to be found");
        int a = sc.nextInt();
        for(int i=0;i<n;i++){
            if(a==values[i]){
                System.out.println(i+" is the index of the number "+a);
            }
        }
    }
}
