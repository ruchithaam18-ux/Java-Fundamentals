public class Q4_Pattern {
    public static void main(String [] args){
        // Inverted half pyramid
        int n=4;
        int m = 4;
        for(int i=1;i<=n;i++){
            for(int j=m;j>=i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
