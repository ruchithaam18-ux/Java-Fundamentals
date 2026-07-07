import java.util.*;
public class Arrays_2D {

    public static void main (String [] args){
        // syntax: type[][] arrayName = new type[rows][columns];
         System.out.println("Enter the number of rows");
         Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
        System.out.println("Enter the number of columns");
        int m = sc.nextInt();
        System.out.println("Enter the elements of the array");
        int a[][] = new int[n][m];
        for(int i =0;i<n;i++){
            for(int j=0;j<m;j++){
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("The matrix is: ");
        for(int i =0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("Enter the number's indices to be searched");
        int b= sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(a[i][j] ==b){
                    System.out.println("The indices of the number "+b+" is: "+i+","+j);
                }
            }
        }

    }
}
