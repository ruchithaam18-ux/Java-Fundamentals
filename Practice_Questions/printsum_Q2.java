import java.util.*;
public class printsum_Q2 {
    public static void main (String [] args){
        System.out.print("Enter the first number:");
        Scanner a = new Scanner(System.in);
        int num1 = a.nextInt();
        System.out.print("Enter the second number:");
        int num2 = a.nextInt();
        int sum = num1+num2;
        System.out.print("The sum:"+sum);
        a.close();
    }
    
}
