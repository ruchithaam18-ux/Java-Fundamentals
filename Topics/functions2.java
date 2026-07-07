import java.util.*;
public class functions2 {
    public static int sum(int a, int b){
        int sum = a+b;
        return sum; // return a+b;
    }
    public static int product (int a, int b){
        int product = a*b;
        return product; // return a*b;
    }
    public static int difference(int a, int b){
        int difference = b-a;
        return difference;
    }
    public static void main (String [] args){
        System.out.print("Please enter the two numbers: ");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("The sum of the two numbers is: "+sum(num1,num2));
        System.out.println("The product of the two numbers is: "+product(num1,num2));
        System.out.println("The Difference of the two numbers is: "+difference(num1,num2));
    }
}
