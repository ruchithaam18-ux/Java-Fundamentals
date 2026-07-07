import java.util.*;
public class ContitionalStatements
{
    // if else statement
    // Example 1
    public static void main(String args[])
    {
        System.out.print("Please enter your age: ");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
    if(age>=18)
    {
        System.out.println("You are eligible to vote! Congratulations!");
    }
    else
    {
        System.out.println("Sorry! You are not eligible to vote");
    }
    
    // if else statement
    // Example 2
    if(age%2==0)
    {
        System.out.println("The number is even");
    }
    else
    {
        System.out.println("The number is odd");
    }   
  
    // if else if statement
    System.out.print("Please enter a number:");
    int a = sc.nextInt();
    System.out.print("Please enter another number:");
    int b = sc.nextInt();
    if(a==b){
        System.out.println("The two numbers are equal");
    } else if(a>b){
        System.out.println(a+" is greater than "+b);
    }else{
        System.out.println(b+" is greater than "+a);
    }
    sc.close();
}
// if(num%2==0) system.out.println("The number is even"); is also correct even though there is no {}
// because there is only one statement in the if block. 
// But it is a good practice to use {} even for one statement in the if block.
}