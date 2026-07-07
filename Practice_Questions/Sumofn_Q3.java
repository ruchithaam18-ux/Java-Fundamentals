import java.util.*;
public class Sumofn_Q3 {
    public static void main(String [] args){
        System.out.print("Enter a natural number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum =0;
        for(int i =1;i<=n;i++){
            sum= sum+i;
        }
            System.out.println("The sum of first "+n+" natural numbers is: "+sum);

    }
}
