import java.util.*;
public class findFactorial {
    public static int factorial(int n){
        int result = 1;
        for(int i=n;i>=1;i--){
            result = result*i;
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println("Please enter a number to know its factorial: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<0){
            System.out.println("Invalid Input");
        }else {
            System.out.println("The factorial of the number is: " + factorial(n));
        }
    }
}
