import java.util.*;
public class ContitionalStatements2 {
    public static void main (String args[]){
        int choice;
        System.out.println("1. English Greetings");
        System.out.println("2. Indian Greetings");
        System.out.println("3. French Greetings");   
        System.out.print("Choose an option:");
        Scanner sc = new Scanner(System.in);
        choice = sc.nextInt();
        switch(choice){
            case 1: System.out.println("Hello!"); // can use {} also for each case if there are multiple statements
            break;
            case 2: System.out.println("Namaste!");
            break; 
            case 3: System.out.println("Bonjour!");
            break;
            default: System.out.println("Invalid choice!");
            }
            sc.close();
    }
    // you can also use if-else statements instead of switch-case for the same logic
    // if(choice ==1){
    //     System.out.println("Hello!");
    // } else if(choice == 2){
    //     System.out.println("Namaste!");
    // } else if(choice == 3){
    //     System.out.println("Bonjour!");
    // } else {
    //     System.out.println("Invalid choice!");
    // }
}

